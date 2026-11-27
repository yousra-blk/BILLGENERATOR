package ProjectsClasses;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ReceiptDAO {

    public static int createReceipt(int cashierId, double total) {
//Insert a new row in table receipts
        String sql ="INSERT INTO receipts(cashier_id, total) VALUES (?, ?) RETURNING id";

        try (Connection conn = BDConnections.connect(); //opens connection to PostgreSQL
        		//prepare SQL
        		 PreparedStatement pst = conn.prepareStatement(sql)) {
          // put cashierId into first ?
            pst.setInt(1, cashierId);
        // put total into second ?
            pst.setDouble(2, total);
         // execute SQL
            ResultSet rs = pst.executeQuery();
            // get generated receipt id
            if (rs.next()) {
                return rs.getInt("id");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1;
    }
}
