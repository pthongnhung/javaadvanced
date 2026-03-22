package session1;

import java.sql.*;

public class DBContext {
//    Phan 1:Viec khoi tao ket noi den co so du lieu lien tuc ma khong dong(clode) hoac khong quan ly trap trung gay ra nhieu van de nghiem trong n:
//    1: Ro ri tai nguyen
//       -Moi lan goi getConnectioṇ̣̣̣̣ se tao ra ket noi moi
//       -Neu khong dong lai, cac connetction van chiem ram, socket mang
//       -Sau thoi gian dai->tai nguyen can kiet
//    2: Het ket noi (connection Exhaustion)
//       -Database chỉ cho phép số lượng connection giới hạn.
//       -Khi mở quá nhiều mà không đóng:
//              → Không thể tạo connection mới
//              → Các chức năng truy vấn bị dừng
//    3: Lỗi “Communications link failure”
    //    -Connection cũ bị timeout hoặc bị đóng từ phía server.
    //    -Nhưng ứng dụng vẫn cố sử dụng → gây lỗi.
    //    -Đây là nguyên nhân hệ thống bị treo sau vài giờ.

    private static final String URL = "jdbc:mysql://192.168.1.10:3306/Hospital_DB";
    private static final String USER = "admin";
    private static final String PASSWORD = "method123";

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public void getPatients() {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = getConnection();
            ps = conn.prepareStatement("SELECT * FROM patients");
            rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(rs.getInt("id") + " - " + rs.getString("name"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

}