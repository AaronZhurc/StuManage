import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
//此处JDBCUtils类中还有添加其他便于数据库操作的函数
public class jdbcUtils {
	static {
		try {
			Class.forName("oracle.jdbc.OracleDriver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
	public static Connection GetConnection() {
		Connection con=null;
		try {
		String url="jdbc:oracle:thin:@localhost:1521:xe";
		String name="C##USER1";//数据库用户名
		String pass="123456";//数据库密码
		con=DriverManager.getConnection(url,name,pass);
		}catch(SQLException e) {
			e.printStackTrace();
		}
			return con;
	}
	public static void closeResource(Connection con,Statement stat,ResultSet rs) {
		if(rs!=null)
			try {
				rs.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		if(stat!=null)
			try {
				stat.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		if(con!=null)
			try {
				con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
	}
	public static void closeResource(Connection con,Statement stat) {
		if(stat!=null)
			try {
				stat.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		if(con!=null)
			try {
				con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
	}
	public static void closeResource(Connection con) {
		if(con!=null)
			try {
				con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
	}
	
}