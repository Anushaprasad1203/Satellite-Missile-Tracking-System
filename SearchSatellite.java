import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class SearchSatellite {

    public SearchSatellite(String searchName){

        JFrame frame = new JFrame("Search Result");

        DefaultTableModel model = new DefaultTableModel();
        JTable table = new JTable(model);

        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Agency");
        model.addColumn("Orbit");
        model.addColumn("Launch Date");
        model.addColumn("Status");

        try{

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM satellites WHERE satellite_name LIKE ?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1,"%"+searchName+"%");

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("satellite_name"),
                        rs.getString("agency"),
                        rs.getString("orbit_type"),
                        rs.getString("launch_date"),
                        rs.getString("mission_status")
                });
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        JScrollPane sp = new JScrollPane(table);

        frame.add(sp);
        frame.setSize(600,400);
        frame.setVisible(true);
    }
}