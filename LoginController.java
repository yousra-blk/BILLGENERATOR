package ProjectsClasses;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.sql.*;

public class LoginController {

    @FXML private TextField identificationField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

    public static int loggedInCashierId = -1;
    public static String loggedInName = "";

    @FXML
    private void handleLogin() {
        String idText  = identificationField.getText().trim();
        String password = passwordField.getText().trim();

        // check nothing is empty
        if (idText.isEmpty() || password.isEmpty()) {
            errorLabel.setText("Please fill in both fields!");
            return;
        }

        // make sure the id is actually a number
        int cashierId;
        try {
            cashierId = Integer.parseInt(idText);
        } catch (NumberFormatException e) {
            errorLabel.setText("ID must be a number!");
            return;
        }

        // connect to database
        Connection conn = BDConnections.connect();
        if (conn == null) {
            errorLabel.setText("Database connection failed!");
            return;
        }

        try {
            // find cashier with this id and password
            String sql = "SELECT id, first_name, last_name FROM cashiers WHERE id = ? AND password = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, cashierId);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                // cashier found — save their info
                loggedInCashierId = rs.getInt("id");
                loggedInName = rs.getString("first_name") + " " + rs.getString("last_name");
                openMainApp();
            } else {
                errorLabel.setText("Wrong ID or password!");
            }

            conn.close();

        } catch (SQLException e) {
            errorLabel.setText("Error: " + e.getMessage());
        }
    }

    private void openMainApp() {
        try {
            java.io.File fxmlFile = new java.io.File(
                "C:\\Users\\MAY TECH STORE\\eclipse-workspace\\BillGenerator\\src\\bill.fxml"
            );
            Parent root = FXMLLoader.load(fxmlFile.toURI().toURL());
            Scene scene = new Scene(root, 540, 620);

            // get current window and swap the scene
            Stage stage = (Stage) identificationField.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Bill Generator");

        } catch (Exception e) {
            errorLabel.setText("Failed to open app: " + e.getMessage());
        }
    }
}