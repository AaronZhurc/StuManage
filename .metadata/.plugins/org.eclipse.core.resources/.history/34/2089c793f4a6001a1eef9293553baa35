import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.awt.event.ActionEvent;
import javax.swing.JPasswordField;

public class LoginWindow extends JFrame {

	private JPanel contentPane;
	private JTextField textField_Id;
	private JTextField textField_Pass;
	private JPasswordField passwordField;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					LoginWindow frame = new LoginWindow();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public LoginWindow() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(null);
		setContentPane(contentPane);
		
		JLabel lblNewLabel = new JLabel("\u5B66\u53F7");
		lblNewLabel.setBounds(120, 62, 36, 21);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("\u5BC6\u7801");
		lblNewLabel_1.setBounds(120, 115, 36, 21);
		contentPane.add(lblNewLabel_1);
		
		textField_Id = new JTextField();
		textField_Id.setBounds(168, 59, 96, 27);
		contentPane.add(textField_Id);
		textField_Id.setColumns(10);		
		
		passwordField = new JPasswordField();
		passwordField.setBounds(168, 112, 96, 27);
		contentPane.add(passwordField);
		
		JButton btn_Login = new JButton("\u767B\u5F55");
		btn_Login.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				if(login(textField_Id.getText(), passwordField.getText())==true) {
					JOptionPane.showMessageDialog(null, "已登录上", "登录",JOptionPane.INFORMATION_MESSAGE);
					CtrlWindow ctrlw=new CtrlWindow();
					ctrlw.setVisible(true);
					dispose();
				}else {
					JOptionPane.showMessageDialog(null, "登录失败", "登录",JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		btn_Login.setBounds(154, 172, 123, 29);
		contentPane.add(btn_Login);
		

	}
	public static boolean login(String id,String pass) {
		String sql="select * from student where stuid="+id;
		String passb=null;
		Connection conn=null;
		Statement stmt=null;
		ResultSet rs=null;
		try {
			conn=jdbcUtils.GetConnection();
			stmt=conn.createStatement();
			rs=stmt.executeQuery(sql);
			while(rs.next()) {//当前所指向的下一次记录
				passb=rs.getString("spassword");
				if(pass.equals(passb)) {
					return true;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			jdbcUtils.closeResource(conn, stmt, rs);
		}
		return false;
	}
}
