import javafx.animation.PauseTransition;
import javafx.scene.Scene;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.StackPane;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.image.Image;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.util.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
// Game class manages the main logic of the tank game
public class Game {
    private static PlayerTank playerTank;
    private static int lives = 3;
    private static int score = 0;
    public static GraphicsContext lastGraphics; // Used for drawing effects
    private static ArrayList<EnemyTank> enemies = new ArrayList<>();  // List of enemy tanks
    private Random random = new Random(); // For generating random positions
    private static GameState gameState = GameState.RUNNING; // Game state starts the Running state

    // Sets up the initial game scene
    public Scene beginningScene() {
        Canvas canvas = new Canvas(40 * 32, 30 * 32); // Create canvas of size 1280x960
        GraphicsContext graphicsContext;
        graphicsContext = canvas.getGraphicsContext2D();
        lastGraphics = graphicsContext;
        // Create player tank at initial position
        playerTank = new PlayerTank(75,25*32,Direction.UP );
        // Draw initial scene
        drawScene(graphicsContext);

        Scene scene = new Scene(new StackPane(canvas));
        scene.setOnKeyPressed(event -> {  // Handle keyboard input
            switch (event.getCode()) {
                case P: // Pause/resume the game
                    if (gameState == GameState.RUNNING) {
                        gameState = GameState.PAUSED;
                    } else if (gameState == GameState.PAUSED) {
                        gameState = GameState.RUNNING;
                    }
                    break;
                    case R: // Restart the game after game over
                        if (gameState == GameState.STOPPED) {
                            restart();
                            gameState = GameState.RUNNING;
                        }
                        break;
                        case ESCAPE: // Exit the game
                            System.exit(0);
                        default: // Move or fire if game is running
                            if (gameState == GameState.RUNNING) {
                                playerInput(event.getCode());
                            }
                            break;
            }});
        // Timeline to spawn enemies every 2 seconds
        javafx.animation.Timeline enemyComes = new javafx.animation.Timeline(
                new javafx.animation.KeyFrame(Duration.seconds(2), event -> {
                    if (gameState != GameState.RUNNING || enemies.size() >=7 ) { return; }
                    double x = 32 + random.nextInt(40*32 -32*2);
                    double y = 32;
                    Direction direction = Direction.DOWN;
                    EnemyTank enemyTank = new EnemyTank(x,y,direction);
                    if (!tankPlaceCheck(enemyTank, x, y) ) {
                        enemies.add(enemyTank);
                    }
                })
        );
        enemyComes.setCycleCount(javafx.animation.Animation.INDEFINITE);
        enemyComes.play();
        // Main game loop to update and draw the game
        javafx.animation.AnimationTimer games = new javafx.animation.AnimationTimer(){
            public void handle(long now) {
                if (gameState != GameState.RUNNING) {
                    drawScene(graphicsContext);
                    return;
                }
                // Move and let enemies fire
                for (EnemyTank tank : enemies) {
                    tank.move();
                    if (Math.random() < 0.01){
                        tank.fire();
                    }
                }
                drawScene(graphicsContext);  // Update screen
            }
        };
        games.start();
        return scene;
    }
    // Handle player input (move or fire)
    public void playerInput(KeyCode code) {
        if (code == KeyCode.UP) {
            playerTank.setDirection(Direction.UP);
            playerTank.move();
        } else if (code == KeyCode.DOWN) {
            playerTank.setDirection(Direction.DOWN);
            playerTank.move();
        } else if (code == KeyCode.LEFT) {
            playerTank.setDirection(Direction.LEFT);
            playerTank.move();
        } else if (code == KeyCode.RIGHT) {
            playerTank.setDirection(Direction.RIGHT);
            playerTank.move();
        } else if (code == KeyCode.X) {
            playerTank.fire();

        }
    }
    // Draw the entire scene (background, tanks, bullets, UI)
    public static void drawScene(GraphicsContext graphicsContext) {
        graphicsContext.save();
        graphicsContext.clearRect(0,0,40*32, 30*32);
        graphicsContext.setFill(Color.BLACK);
        graphicsContext.fillRect(0,0, 40*32, 30*32);
        MapInformation.mapCreator(graphicsContext); // Draw map

        drawTank(graphicsContext, playerTank); // Draw player tank

        for(EnemyTank tank: enemies){
            drawTank(graphicsContext, tank); // Draw enemy tanks
        }
        Iterator<Bullet> bulletIterator = playerTank.getBullets().iterator();
        // Handle player's bullets
        while (bulletIterator.hasNext()) {
            Bullet bullet = bulletIterator.next();
            if (bullet.checkCollision(enemies)) {
                bulletIterator.remove(); // Bullet hits enemy
            }else {
                bullet.move();
                lastGraphics.drawImage(bullet.getBulletImage(),bullet.getX(),bullet.getY(),8,8);
            }
        }
        // Handle enemy bullets
        for (EnemyTank enemy : enemies) {
            Iterator<Bullet> enemyBullets = enemy.getBullets().iterator();
            while (enemyBullets.hasNext()) {
                Bullet bullet = enemyBullets.next();
                if (bullet.checkCollision(playerTank)) {
                    enemyBullets.remove(); // Bullet hits player
                } else {
                    bullet.move();
                    graphicsContext.drawImage(bullet.getBulletImage(), bullet.getX(), bullet.getY(), 8, 8);
                }
            }
        }
        // Display score and lives
        graphicsContext.setFill(Color.WHITE);
        graphicsContext.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        graphicsContext.fillText("Score: " + score, 33, 60);
        graphicsContext.fillText("Lives: " + lives, 33, 80);
        // Show pause or game over screen
        if (gameState == GameState.PAUSED) {
            graphicsContext.setFill(Color.YELLOW);
            graphicsContext.setFont(Font.font("Arial", FontWeight.BOLD, 50));
            graphicsContext.fillText("PAUSED", 500, 300);
        }else if (gameState == GameState.STOPPED) {
            graphicsContext.setFill(Color.RED);
            graphicsContext.setFont(Font.font("Arial", FontWeight.BOLD, 30));
            graphicsContext.fillText("GAME OVER! ", 500, 300);
            graphicsContext.fillText("YOUR SCORE: " + score, 500, 330);
            graphicsContext.fillText("PRESS R TO RESTART", 500, 360) ;
        }
    }
    // Draw a tank on screen with rotation
    public static void drawTank(GraphicsContext graphicsContext, Tank tank) {
        double x = tank.getX();
        double y = tank.getY();
        double centerX = x +16;
        double centerY = y +16;
        double rotationAngle = 0;

        if (tank.getDirection() == Direction.UP) {
            rotationAngle = 270;
        }else if (tank.getDirection() == Direction.DOWN) {
            rotationAngle = 90;
        }else if (tank.getDirection() == Direction.LEFT) {
            rotationAngle = 180;
        }else if (tank.getDirection() == Direction.RIGHT) {
            rotationAngle = 0;
        }

        graphicsContext.save();
        graphicsContext.translate(centerX, centerY);
        graphicsContext.rotate(rotationAngle);
        graphicsContext.drawImage(tank.tankImage, -16, -16, 32, 32);
        graphicsContext.restore();
    }
    // Check if a tank is about to move to an invalid position
    public static boolean tankPlaceCheck(Tank checkTank, double targetX, double targetY) {
        if (checkTank instanceof PlayerTank) {
            for (EnemyTank enemyTank: enemies) {
                if(checkThePlace(targetX, targetY, enemyTank.getX() , enemyTank.getY()) ) {
                    return true; // Collision detected
                }
            }
        }else if (checkTank instanceof EnemyTank) {
            for (EnemyTank enemyTank : enemies) {
                if (enemyTank != checkTank && checkThePlace(targetX, targetY, enemyTank.getX(), enemyTank.getY()) ) {
                    return true;
                }
            }
            if (checkThePlace(targetX, targetY, playerTank.getX(), playerTank.getY()) ) {
                return true;
            }
        }
        return false;
    }
    // Place detection between two tanks
    public static boolean checkThePlace(double targetX, double targetY, double x2, double y2) {
        double tileSize = 32;
        return targetX < x2 + tileSize && targetX + tileSize > x2 && targetY < y2 + tileSize  && targetY + tileSize  > y2;
    }
    // Increase score by 100
    public static void increaseScore() {
        score += 100;
    }
    // Show small explosion animation (e.g. for bullet hitting wall)
    public static void smallExplosionEffect(double x, double y) {
        Image smallCollisionImage = new Image("smallExplosion.png");
        lastGraphics.drawImage(smallCollisionImage, x, y, 35, 35);
        PauseTransition pause = new PauseTransition(Duration.millis(1500));
        pause.setOnFinished(e -> {
            drawScene(lastGraphics);
        });
        pause.play();
    }
    // Show big explosion animation (e.g. enemy destroyed)
    public static void explosionEffect(double x, double y) {
        Image collisionImage = new Image("explosion.png");
        lastGraphics.drawImage(collisionImage, x, y, 40, 40);
        PauseTransition pause = new PauseTransition(Duration.millis(1500));
        pause.setOnFinished(e -> {
            drawScene(lastGraphics);
        });
        pause.play();
    }
    // Handle what happens when player is hit
    public static void playerWasShot(){
        lives--;
        if (lives <= 0) {
            gameState = GameState.STOPPED; // Game over
        }else {
            playerTank.startPosition();  // Replace
        }
    }
    // Restart the game
    public static void restart(){
        lives = 3;
        score = 0;
        enemies.clear();
        playerTank = new PlayerTank(75,25*32,Direction.UP );
    }
}
