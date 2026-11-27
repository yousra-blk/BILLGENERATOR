package ProjectsClasses;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {

        // load LOGIN screen first — not bill.fxml
        java.io.File fxmlFile = new java.io.File(
            "C:\\Users\\MAY TECH STORE\\eclipse-workspace\\BillGenerator\\src\\login.fxml"
        );
        Parent root = FXMLLoader.load(fxmlFile.toURI().toURL());

        // login window is wider because of the split design
        Scene scene = new Scene(root, 720, 420);

        stage.setTitle("Bill Generator — Login");
        stage.setScene(scene);

        // icon stays the same
        stage.getIcons().add(new javafx.scene.image.Image(
            new java.io.FileInputStream(
                "C:\\Users\\MAY TECH STORE\\eclipse-workspace\\BillGenerator\\src\\icon.png"
            )
        ));

        stage.show();
    }
}