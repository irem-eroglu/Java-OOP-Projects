import javafx.scene.image.Image;
import java.util.ArrayList;
import java.util.Iterator;
//  Represents a bullet shot by either the player or an enemy.
public class Bullet {
    private double x, y; // Bullet's current position
    private Direction direction; // Direction the bullet is moving
    private Image bulletImage; // Visual representation of the bullet
    private double bulletSpeed; // Speed at which the bullet travels
    public Bullet(double x, double y, Direction direction) { // Constructs a Bullet object with initial position and direction.
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.bulletImage = new Image("bullet.png");
        this.bulletSpeed = 13.0;
    }
    // Updates the bullet's position based on its direction.
    public void move() {
        switch (direction) {
            case UP:
                y -= bulletSpeed;
                break;
                case DOWN:
                    y += bulletSpeed;
                    break;
                    case LEFT:
                        x -= bulletSpeed;
                        break;
                        case RIGHT:
                            x += bulletSpeed;
                            break;
                            default:
                                break;
        }
    }
    public double getX() {
        return x;
    }
    public double getY() {
        return y;
    }
    public Direction getDirection() {
        return direction;
    }
    public Image getBulletImage() {
        return bulletImage;
    }
    // Checks if the bullet has collided with a wall, enemy tank, or the player tank. Target the object to check collision against. True if a collision occurred, false otherwise.
    public boolean checkCollision(Object target) {
        // Check if bullet hits a wall
        if (MapInformation.wallCheck(x, y)) {
            Game.smallExplosionEffect(x, y);
            return true;
        }
        // Check collision with enemy tanks
        if (target instanceof ArrayList<?>) {
            ArrayList<?> targetList = (ArrayList<?>) target;
            if (!targetList.isEmpty() && targetList.get(0) instanceof EnemyTank) {
                Iterator<?> iterator = targetList.iterator();
                while (iterator.hasNext()) {
                    EnemyTank enemyTank = (EnemyTank) iterator.next();
                    double x_axis = enemyTank.getX();
                    double y_axis = enemyTank.getY();
                    if (x >= x_axis && x <= x_axis +32 && y >= y_axis && y <= y_axis +32  ){
                        Game.explosionEffect(x , y);
                        Game.increaseScore();
                        iterator.remove(); // Remove enemy tank upon hit
                        return true;
                    }
                }
            }
        }
        // Check collision with player tank
        if (target instanceof PlayerTank) {
            PlayerTank playerTank = (PlayerTank) target;
            double x_axis = playerTank.getX();
            double y_axis = playerTank.getY();
            if (x >= x_axis && x <= x_axis +32 && y >= y_axis && y <= y_axis +32  ){
                Game.explosionEffect(x , y);
                Game.playerWasShot();
                return true;
            }
        }
        return false;  // No collision detected
    }
}
