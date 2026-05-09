import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.shape.Rectangle;

/*
public class Example extends Application {
    public void start(Stage primaryStage) {
        primaryStage.setTitle("tank 2025");

        Label label = new Label("Hello World");
        Scene scene = new Scene(label, 1000, 1000);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}*/

/*public class Example extends Application {
    int count = 0;
    public void start(Stage Stage) {
        Label label = new Label("Count = 0");
        Button button = new Button("Increment");
        button.setOnAction(e -> {
            count++;
            label.setText("Count = " + count);
        });
        VBox root = new VBox(10, label, button);
        root.setAlignment(Pos.CENTER);
        Scene scene = new Scene(root, 1200, 800);
        Stage.setScene(scene);
        Stage.setTitle("Counter App");
        Stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
public class Example extends Application {
    public void start(Stage primaryStage) {
        Group root = new Group();
        Scene scene = new Scene(root, 500, 600);
        scene.setFill(Color.LAWNGREEN);
        primaryStage.setScene(scene);
        Rectangle rec = new Rectangle();
        rec.setX(250);
        rec.setY(450);
        rec.setWidth(40);
        rec.setHeight(40);
        root.getChildren().add(rec);
        rec.setFill(Color.RED);
        primaryStage.show();
        scene.setOnKeyPressed(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent event) {
                System.out.println(event.getCode());
                rec.setX(rec.getX() + 2);
            }
        }-> {})

    }
}*/