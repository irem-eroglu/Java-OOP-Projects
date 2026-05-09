// Entry point for the JavaFX application
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    // This method is called when the application starts
    public void start(Stage primaryStage) {
        Game game = new Game(); // Create a new game instance
        Scene scene = game.beginningScene(); // Get the initial scene of the game
        primaryStage.setScene(scene);  // Set the scene on the main window
        primaryStage.setTitle("Tank 2025"); // Set the window title
        primaryStage.show();  // Display the window
    }
    // Launches the JavaFX application
    public static void main(String[] args) {
        launch(args);
    }
}