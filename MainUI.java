import javax.swing.*;

public class MainUI {

public static void main(String[] args) {

    JOptionPane.showMessageDialog(null,
            "Welcome to Satellite Mission Tracker\nManage and monitor satellite missions efficiently.",
            "Welcome",
            JOptionPane.INFORMATION_MESSAGE);

    JFrame frame = new JFrame("Satellite Mission Tracker");

    JLabel title = new JLabel("Satellite Mission Tracker");
    title.setBounds(150,10,250,30);
    title.setFont(new java.awt.Font("Arial",java.awt.Font.BOLD,16));

    JLabel l1 = new JLabel("Satellite Name");
    JLabel l2 = new JLabel("Agency");
    JLabel l3 = new JLabel("Orbit Type");
    JLabel l4 = new JLabel("Launch Date (YYYY-MM-DD)");
    JLabel l5 = new JLabel("Mission Status");

    JTextField t1 = new JTextField();
    JTextField t2 = new JTextField();
    JTextField t4 = new JTextField();

    String[] orbitOptions = {"LEO","MEO","GEO","Polar","Lunar","Mars Orbit","Solar Orbit","L2 Orbit","Earth Orbit","Comet Orbit","Asteroid Orbit"};
    JComboBox<String> orbitBox = new JComboBox<>(orbitOptions);

    String[] statusOptions = {"Active","Completed","Failed","Planned"};
    JComboBox<String> statusBox = new JComboBox<>(statusOptions);

    JButton addBtn = new JButton("Add Satellite");
    JButton viewBtn = new JButton("View Satellites");
    JButton searchBtn = new JButton("Search Satellite");

    l1.setBounds(50,60,120,30);
    l2.setBounds(50,110,120,30);
    l3.setBounds(50,160,120,30);
    l4.setBounds(50,210,120,30);
    l5.setBounds(50,260,120,30);

    t1.setBounds(200,60,200,30);
    t2.setBounds(200,110,200,30);
    orbitBox.setBounds(200,160,200,30);
    t4.setBounds(200,210,200,30);
    statusBox.setBounds(200,260,200,30);

    addBtn.setBounds(200,310,150,40);
    viewBtn.setBounds(200,360,150,40);
    searchBtn.setBounds(200,410,150,40);

    frame.add(title);

    frame.add(l1);
    frame.add(l2);
    frame.add(l3);
    frame.add(l4);
    frame.add(l5);

    frame.add(t1);
    frame.add(t2);
    frame.add(orbitBox);
    frame.add(t4);
    frame.add(statusBox);

    frame.add(addBtn);
    frame.add(viewBtn);
    frame.add(searchBtn);

    frame.setSize(500,500);
    frame.setLayout(null);
    frame.setLocationRelativeTo(null);
    frame.setVisible(true);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    addBtn.addActionListener(e -> {

        String name = t1.getText();
        String agency = t2.getText();
        String orbit = orbitBox.getSelectedItem().toString();
        String launchDate = t4.getText();
        String status = statusBox.getSelectedItem().toString();

        if(name.isEmpty() || agency.isEmpty() || launchDate.isEmpty()){
            JOptionPane.showMessageDialog(frame,"Please fill all fields");
            return;
        }

        Satellite s = new Satellite(name, agency, orbit, launchDate, status);

        boolean inserted = SatelliteDAO.addSatellite(s);

        if(inserted){
            JOptionPane.showMessageDialog(frame,"Satellite Added Successfully!");
        } else {
            JOptionPane.showMessageDialog(frame,"Error inserting satellite.");
        }

        t1.setText("");
        t2.setText("");
        t4.setText("");
        orbitBox.setSelectedIndex(0);
        statusBox.setSelectedIndex(0);
    });

    viewBtn.addActionListener(e -> new ViewSatellite());

    searchBtn.addActionListener(e -> {

        String name = JOptionPane.showInputDialog(frame,"Enter Satellite Name");

        if(name != null && !name.isEmpty()){
            new SearchSatellite(name);
        }

    });

}

}
