import javafx.scene.image.Image;
import java.util.ArrayList;
import java.util.Random;
// Abstract class representing a tank (either player or enemy)
public abstract class Tank {
    private double x, y; // Position of the tank
    private Direction direction; // Current direction of the tank
    Image tankImage; // Current image of the tank
    Image tankImage1; // First animation frame
    Image tankImage2; // Second animation frame
    boolean imageNumber = true; // Used to switch between tankImage1 and tankImage2
    // List of bullets fired by the tank
    protected ArrayList<Bullet> bullets = new ArrayList<>();
    // Constructor to initialize tank position and direction
    public Tank(double x, double y, Direction direction) {
        this.x = x;
        this.y = y;
        this.direction = direction;
    }
    // Abstract methods to be implemented by subclasses
    public abstract void move();
    public abstract void fire();

    public Direction getDirection() {
        return direction;
    }
    public void setDirection(Direction direction) {
        this.direction = direction;
    }
    public double getX() {
        return x;
    }
    public void setX(double x) {
        this.x = x;
    }
    public double getY() {
        return y;
    }
    public void setY(double y) {
        this.y = y;
    }
    public ArrayList<Bullet> getBullets() {
        return bullets;
    }
    // Switches between the two tank images for animation
    public void changeImage() {
        imageNumber = !imageNumber;
        if (imageNumber) {
            this.tankImage = tankImage1;
        }else {
            this.tankImage = tankImage2;
        }
    }
}
// Class representing the player's tank
class PlayerTank extends Tank {
    private long lastFire = 0; // For cooldown interval
    private static final long FIRE_INTERVAL = 350;
    public PlayerTank(double x, double y, Direction direction) {
        super(x, y, direction);
        this.tankImage1 = new Image("yellowTank1.png");
        this.tankImage2 = new Image("yellowTank2.png");
        this.tankImage = tankImage1;
    }
    // Handles movement based on current direction and avoids obstacles
    @Override
    public void move() {
        double speed = 9;
        double X = getX();
        double Y = getY();
        // Change position based on direction
        switch (getDirection()){
            case UP:
                Y -= speed;
                break;
                case DOWN:
                    Y += speed;
                    break;
                    case LEFT:
                        X -= speed;
                        break;
                        case RIGHT:
                            X += speed;
                            break;
                            default:
                                break;
        }
        double targetX = X + 16;
        double targetY = Y+ 16;
        // Move only if there's no wall and no collision with other tanks
        if (!MapInformation.wallCheck(targetX, targetY) && !Game.tankPlaceCheck(this , X, Y)) {
            setX(X);
            setY(Y);
        }
        // Animate tank movement
        changeImage();
    }
    // Fires a bullet in the current direction
    public void fire() {
        long now = System.currentTimeMillis();
        if (now - lastFire >= FIRE_INTERVAL) { // Check if it has been fired recently
            double bulletX = getX();
            double bulletY = getY();
            bullets.add(new Bullet(bulletX ,bulletY, getDirection()));
            lastFire = now;
        }

    }
    // Resets player tank to initial position
    public void startPosition(){
        super.setX(75);
        super.setY(25*32);
    }
}
// Class representing an enemy tank
class EnemyTank extends Tank {
    private int directionCounter = 0;  // Used to periodically change direction
    private Random rand = new Random();// For random direction selection
    private long lastFire = 0;
    private static final long FIRE_INTERVAL = 500;
    public EnemyTank(double x, double y, Direction direction) {
        super(x, y, direction);
        this.tankImage1 = new Image("whiteTank1.png");
        this.tankImage2 = new Image("whiteTank2.png");
        this.tankImage = tankImage1;
    }
    // Handles enemy tank movement and random direction changes
    @Override
    public void move() {
        double speed = 7;
        double X = getX();
        double Y = getY();
        // Every 45 moves, randomly change direction
        if (directionCounter % 45 == 0) {
            Direction[] directions = Direction.values();
            setDirection(directions[rand.nextInt(directions.length)]);
        }
        // Move based on current direction
        switch (getDirection()){
            case UP:
                Y -= speed;
                break;
                case DOWN:
                    Y += speed;
                    break;
                    case LEFT:
                        X -= speed;
                        break;
                        case RIGHT:
                            X += speed;
                            break;
                            default:
                                break;
        }
        // If no obstacle or other tank, move tank; otherwise pick new direction
        double targetX = X + 16;
        double targetY = Y+ 16;
        if (!MapInformation.wallCheck(targetX, targetY) && !Game.tankPlaceCheck(this , X, Y)) {
            setX(X);
            setY(Y);
        }else {
            Direction[] directions = Direction.values();
            setDirection(directions[rand.nextInt(directions.length)]);
        }
        // Animate tank movement
        changeImage();
        directionCounter++;
    }
    // Fires a bullet in the current direction
    public void fire(){
        long now = System.currentTimeMillis();
        if (now - lastFire >= FIRE_INTERVAL) {
            double bulletX = getX();
            double bulletY = getY();
            bullets.add(new Bullet(bulletX ,bulletY, getDirection()));
            lastFire = now;
        }

    }
}
