import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SatelliteDAO {

public static boolean addSatellite(Satellite s) {

    boolean result = false;

    try {

        Connection con = DBConnection.getConnection();

        String query = "INSERT INTO satellites (satellite_name, agency, orbit_type, launch_date, mission_status) VALUES (?,?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, s.getName());
        ps.setString(2, s.getAgency());
        ps.setString(3, s.getOrbit());
        ps.setString(4, s.getLaunchDate());
        ps.setString(5, s.getStatus());

        int rows = ps.executeUpdate();

        if(rows > 0){
            result = true;
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return result;
}

}
