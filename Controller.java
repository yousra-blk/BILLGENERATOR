package ProjectsClasses;
import java.util.Optional;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class Controller {
	@FXML private TextField nameField;
    @FXML private TextField priceField;
    @FXML private TextField qtyField;
    @FXML private TextArea receiptArea;
    @FXML private ListView<Item> itemList;
    private ReceiptBuilder receiptBuilder = new ReceiptBuilder();
    // one instance lives while the whole app is open
    @FXML
    private void handleAdd() {
        String name      = nameField.getText().trim();//trim bach tnahi the spaces 
        String priceText = priceField.getText().trim();
        String qtyText   = qtyField.getText().trim();
        if (name.isEmpty() || priceText.isEmpty() || qtyText.isEmpty()) {
           showAlert("you need to fill in all the fields!");
            //we dont wanna do throw cuz we dont wanna crash an error
            //we wanna give a friendly alert
            return;}//return stops the method kima return 0
    try{
    	double price = Double.parseDouble(priceText);
    	int qty= Integer.parseInt(qtyText);
    	if (price <= 0 || qty <= 0) {
            showAlert("Price and quantity must be greater than zero!");
            return;
    }//doka we create the item using our item class and then also f reciept builder 
    	Item item = new Item(name, price, qty);
        receiptBuilder.addItem(item);       // add so we calculate teh reciept, for lhssabat 
        itemList.getItems().add(item);//put in the list so its on the list and its shown 
        //so that our list in item added isnt empty
        // clear the input fields for next item
        nameField.clear();
        priceField.clear();
        qtyField.clear();

    } catch (NumberFormatException e) {
        showAlert("Price and Quantity must be valid numbers!");
    }
}//hadi kamel the handle add
    //now well do what happens when we click the generate button 
    @FXML
    private void handleGenerate() {
        if (receiptBuilder.getItems().isEmpty()) {
            showAlert("Add at least one item first!");
            return;
        }

        // get total
        double total = receiptBuilder.getTotal();
        // save to database and get receipt id back
        int receiptId = ReceiptDAO.createReceipt(
            LoginController.loggedInCashierId,
            total
        );

        if (receiptId == -1) {
            showAlert("Failed to save receipt to database!");
            return;
        }

        // build receipt with id and cashier name
        String receipt = receiptBuilder.buildReceipt(
            receiptId,
            LoginController.loggedInName
        );

        receiptArea.setText(receipt);
    }
    //doka we handle the deletion
    @FXML
    private void handleDelete() {
        Item selectedItem = itemList.getSelectionModel().getSelectedItem();

        if (selectedItem == null) {
            showAlert("Please select an item from the list first!");
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Delete Item");
        alert.setHeaderText("Deleting: " + selectedItem.getName());
        alert.setContentText("What do you want to do?");

        // style the popup background
        alert.getDialogPane().setStyle(
        	    "-fx-background-color: #5a2080");
        //styling the header
        alert.getDialogPane().lookup(".header-panel").setStyle(
        	    "-fx-background-color: #5a2080;"
        	);
        	alert.getDialogPane().lookupAll(".label").forEach(node -> {
        		node.setStyle("-fx-text-fill: #fffff2; -fx-font-weight: bold; -fx-font-size: 14px;");
        	});

        ButtonType deleteAll = new ButtonType("Delete Completely");
        ButtonType reduceOne = new ButtonType("Reduce Quantity by 1");
        ButtonType cancel    = new ButtonType("Cancel",
                               ButtonBar.ButtonData.CANCEL_CLOSE);

        alert.getButtonTypes().setAll(deleteAll, reduceOne, cancel);

        // style the buttons AFTER setting them
        alert.getDialogPane().lookupButton(deleteAll).setStyle(
        	    "-fx-background-color: #BC96E6; -fx-text-fill: #210B2C; " +
        	    "-fx-font-weight: bold; -fx-background-radius: 6;"
        	);
        alert.getDialogPane().lookupButton(reduceOne).setStyle(
            "-fx-background-color: #BC96E6; -fx-text-fill: #210B2C; " +
            "-fx-font-weight: bold; -fx-background-radius: 6;"
        );
        alert.getDialogPane().lookupButton(cancel).setStyle(
        	    "-fx-background-color: #42175c; -fx-text-fill: #ffffff; " +
        	    "-fx-border-color: #BC96E6; -fx-border-radius: 6; " +
        	    "-fx-background-radius: 6; -fx-font-weight: bold;"
        	);

        Optional<ButtonType> result = alert.showAndWait();

        if (result.get() == deleteAll) {
            receiptBuilder.removeItem(selectedItem);
            itemList.getItems().remove(selectedItem);

        } else if (result.get() == reduceOne) {
            if (selectedItem.getQuantity() == 1) {
                receiptBuilder.removeItem(selectedItem);
                itemList.getItems().remove(selectedItem);
            } else {
                selectedItem.reduceQuantity();
                itemList.refresh();
            }
        }
    }
    @FXML
    private void handleClear() {
        receiptBuilder.clear();
        itemList.getItems().clear();
        receiptArea.clear();
        nameField.clear();
        priceField.clear();
        qtyField.clear();
    }
    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setContentText(message);
        alert.show();
    }
    }
        
    


