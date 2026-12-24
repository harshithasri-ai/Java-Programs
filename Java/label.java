
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class label extends Application {

    public void start(Stage s) {

        s.setTitle("Creating Label");

        Label b = new Label("This is a Label");

        StackPane r = new StackPane();

        r.getChildren().add(b);

        Scene sc = new Scene(r, 200, 200);

        s.setScene(sc);

        s.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
