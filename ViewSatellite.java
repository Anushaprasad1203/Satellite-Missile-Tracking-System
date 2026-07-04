import java.awt.*;
import java.io.FileWriter;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.*;

public class ViewSatellite {

public ViewSatellite(){

    JFrame frame = new JFrame("Satellite List");

    DefaultTableModel model = new DefaultTableModel();
    JTable table = new JTable(model);

    table.setAutoCreateRowSorter(true);
    table.setRowHeight(25);

    JScrollPane sp = new JScrollPane(table);
    sp.setBounds(20,70,540,250);

    JButton editBtn = new JButton("Edit");
    editBtn.setBounds(20,340,100,40);

    JButton deleteBtn = new JButton("Delete");
    deleteBtn.setBounds(140,340,100,40);

    JButton statsBtn = new JButton("Mission Stats");
    statsBtn.setBounds(260,340,120,40);

    JButton exportBtn = new JButton("Export CSV");
    exportBtn.setBounds(400,340,120,40);

    JLabel filterLabel = new JLabel("Filter Agency:");
    filterLabel.setBounds(20,20,100,30);

    String[] agencies = {"All","ISRO","NASA","ESA","JAXA"};
    JComboBox<String> filterBox = new JComboBox<>(agencies);
    filterBox.setBounds(120,20,120,30);

    JLabel countLabel = new JLabel();
    countLabel.setBounds(420,20,150,30);

    model.addColumn("SL No");
    model.addColumn("ID");
    model.addColumn("Name");
    model.addColumn("Agency");
    model.addColumn("Orbit");
    model.addColumn("Launch Date");
    model.addColumn("Status");

    loadData(model,countLabel,"All");

    filterBox.addActionListener(e -> {
        String agency = filterBox.getSelectedItem().toString();
        loadData(model,countLabel,agency);
    });

    table.getColumnModel().getColumn(6).setCellRenderer(new DefaultTableCellRenderer(){

        public Component getTableCellRendererComponent(
                JTable table,Object value,boolean isSelected,
                boolean hasFocus,int row,int column){

            Component c = super.getTableCellRendererComponent(
                    table,value,isSelected,hasFocus,row,column);

            String status = value.toString();

            if(status.equalsIgnoreCase("Active"))
                c.setBackground(new Color(144,238,144));

            else if(status.equalsIgnoreCase("Completed"))
                c.setBackground(new Color(173,216,230));

            else if(status.equalsIgnoreCase("Failed"))
                c.setBackground(new Color(255,160,122));

            else
                c.setBackground(Color.white);

            return c;
        }
    });

    editBtn.addActionListener(e -> {

        int row = table.getSelectedRow();

        if(row >= 0){

            int id = (int) model.getValueAt(row,1);

            String name = model.getValueAt(row,2).toString();
            String agency = model.getValueAt(row,3).toString();
            String orbit = model.getValueAt(row,4).toString();
            String launch = model.getValueAt(row,5).toString();
            String status = model.getValueAt(row,6).toString();

            String newName = JOptionPane.showInputDialog("Satellite Name:",name);
            String newAgency = JOptionPane.showInputDialog("Agency:",agency);
            String newOrbit = JOptionPane.showInputDialog("Orbit:",orbit);
            String newLaunch = JOptionPane.showInputDialog("Launch Date:",launch);
            String newStatus = JOptionPane.showInputDialog("Status:",status);

            try{

                Connection con = DBConnection.getConnection();
                Statement st = con.createStatement();

                String query =
                "UPDATE satellites SET satellite_name='"+newName+
                "', agency='"+newAgency+
                "', orbit_type='"+newOrbit+
                "', launch_date='"+newLaunch+
                "', mission_status='"+newStatus+
                "' WHERE id="+id;

                st.executeUpdate(query);

                loadData(model,countLabel,"All");

                JOptionPane.showMessageDialog(frame,"Satellite Updated");

            }catch(Exception ex){
                ex.printStackTrace();
            }

        }else{
            JOptionPane.showMessageDialog(frame,"Select a row first");
        }

    });

    deleteBtn.addActionListener(e -> {

        int row = table.getSelectedRow();

        if(row >= 0){

            int id = (int) model.getValueAt(row,1);

            int confirm = JOptionPane.showConfirmDialog(
                    frame,"Delete this satellite?","Confirm",
                    JOptionPane.YES_NO_OPTION);

            if(confirm != JOptionPane.YES_OPTION) return;

            try{

                Connection con = DBConnection.getConnection();
                Statement st = con.createStatement();

                st.executeUpdate(
                        "DELETE FROM satellites WHERE id="+id);

                model.removeRow(row);

                countLabel.setText(
                        "Total: "+model.getRowCount());

            }catch(Exception ex){
                ex.printStackTrace();
            }
        }
    });

    statsBtn.addActionListener(e -> {

        try{

            Connection con = DBConnection.getConnection();

            Statement st1 = con.createStatement();
            ResultSet total = st1.executeQuery(
                    "SELECT COUNT(*) FROM satellites");
            total.next();

            Statement st2 = con.createStatement();
            ResultSet active = st2.executeQuery(
                    "SELECT COUNT(*) FROM satellites WHERE mission_status='Active'");
            active.next();

            Statement st3 = con.createStatement();
            ResultSet completed = st3.executeQuery(
                    "SELECT COUNT(*) FROM satellites WHERE mission_status='Completed'");
            completed.next();

            Statement st4 = con.createStatement();
            ResultSet failed = st4.executeQuery(
                    "SELECT COUNT(*) FROM satellites WHERE mission_status='Failed'");
            failed.next();

            String msg =
                    "Total Satellites: "+total.getInt(1)+"\n"+
                    "Active Missions: "+active.getInt(1)+"\n"+
                    "Completed Missions: "+completed.getInt(1)+"\n"+
                    "Failed Missions: "+failed.getInt(1);

            JOptionPane.showMessageDialog(
                    frame,msg,"Mission Stats",
                    JOptionPane.INFORMATION_MESSAGE);

        }catch(Exception ex){
            ex.printStackTrace();
        }

    });

    exportBtn.addActionListener(e -> {

        try{

            FileWriter writer = new FileWriter("satellites.csv");

            for(int i=0;i<table.getColumnCount();i++)
                writer.write(table.getColumnName(i)+",");

            writer.write("\n");

            for(int i=0;i<table.getRowCount();i++){

                for(int j=0;j<table.getColumnCount();j++)
                    writer.write(table.getValueAt(i,j).toString()+",");

                writer.write("\n");
            }

            writer.close();

            JOptionPane.showMessageDialog(frame,"Exported to satellites.csv");

        }catch(Exception ex){
            ex.printStackTrace();
        }

    });

    frame.add(sp);
    frame.add(editBtn);
    frame.add(deleteBtn);
    frame.add(statsBtn);
    frame.add(exportBtn);
    frame.add(filterLabel);
    frame.add(filterBox);
    frame.add(countLabel);

    frame.setLayout(null);
    frame.setSize(600,420);
    frame.setLocationRelativeTo(null);
    frame.setVisible(true);
}

public void loadData(DefaultTableModel model,
                     JLabel countLabel,
                     String agency){

    model.setRowCount(0);

    try{

        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();

        String query;

        if(agency.equals("All"))
            query = "SELECT * FROM satellites";
        else
            query = "SELECT * FROM satellites WHERE agency='"+agency+"'";

        ResultSet rs = st.executeQuery(query);

        int sl = 1;

        while(rs.next()){

            model.addRow(new Object[]{
                    sl++,
                    rs.getInt("id"),
                    rs.getString("satellite_name"),
                    rs.getString("agency"),
                    rs.getString("orbit_type"),
                    rs.getString("launch_date"),
                    rs.getString("mission_status")
            });
        }

        countLabel.setText("Total: "+model.getRowCount());

    }catch(Exception e){
        e.printStackTrace();
    }
}

}
