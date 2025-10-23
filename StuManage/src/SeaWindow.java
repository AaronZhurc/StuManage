import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Vector;
import java.awt.event.ActionEvent;

public class SeaWindow extends JFrame {

	private JPanel contentPane;
	private JTextField textFieldname;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					SeaWindow frame = new SeaWindow();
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
	public SeaWindow() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 262);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(null);
		setContentPane(contentPane);
		
		JLabel lblNewLabel = new JLabel("\u59D3\u540D");
		lblNewLabel.setBounds(29, 39, 36, 21);
		contentPane.add(lblNewLabel);
		
		textFieldname = new JTextField();
		textFieldname.setBounds(80, 36, 96, 27);
		contentPane.add(textFieldname);
		textFieldname.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("\u5B66\u53F7");
		lblNewLabel_1.setBounds(29, 77, 36, 21);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("\u5BC6\u7801");
		lblNewLabel_2.setBounds(29, 113, 36, 21);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_2_1 = new JLabel("\u7C4D\u8D2F");
		lblNewLabel_2_1.setBounds(29, 149, 36, 21);
		contentPane.add(lblNewLabel_2_1);
		
		JLabel lblNewLabel_3 = new JLabel("\u624B\u673A\u53F7");
		lblNewLabel_3.setBounds(201, 78, 54, 21);
		contentPane.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("\u5BBF\u820D\u53F7");
		lblNewLabel_4.setBounds(201, 113, 54, 21);
		contentPane.add(lblNewLabel_4);
		
		JLabel lblNewLabel_5 = new JLabel("\u6210\u7EE9");
		lblNewLabel_5.setBounds(201, 149, 42, 21);
		contentPane.add(lblNewLabel_5);
		
		JLabel lblstuid = new JLabel("");
		lblstuid.setBounds(80, 77, 81, 21);
		contentPane.add(lblstuid);
		
		JLabel lblpass = new JLabel("");
		lblpass.setBounds(80, 113, 81, 21);
		contentPane.add(lblpass);
		
		JLabel lbladdr = new JLabel("");
		lbladdr.setBounds(80, 149, 81, 21);
		contentPane.add(lbladdr);
		
		JLabel lblmob = new JLabel("");
		lblmob.setBounds(270, 77, 81, 21);
		contentPane.add(lblmob);
		
		JLabel lbldorm = new JLabel("");
		lbldorm.setBounds(270, 113, 81, 21);
		contentPane.add(lbldorm);
		
		JLabel lblres = new JLabel("");
		lblres.setBounds(270, 149, 81, 21);
		contentPane.add(lblres);
		
		JButton btnadd = new JButton("\u641C\u7D22");
		btnadd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String sql="select * from student where sname='"+textFieldname.getText()+"'";
				Connection conn=null;
				Statement stmt=null;
				ResultSet rs=null;
				try {
					conn=jdbcUtils.GetConnection();
					stmt=conn.createStatement();
					rs=stmt.executeQuery(sql);
					while(rs.next()) {
						lblstuid.setText(rs.getString("stuid"));
						lblpass.setText(rs.getString("spassword"));
						lbladdr.setText(rs.getString("address"));
						lblmob.setText(rs.getString("mobile"));
						lbldorm.setText(rs.getString("dorm"));
						lblres.setText(rs.getString("sresult"));
					}
				} catch (Exception ex) {
					ex.printStackTrace();
				} finally {
					jdbcUtils.closeResource(conn, stmt, rs);
				}
			}
		});
		btnadd.setBounds(228, 35, 123, 29);
		contentPane.add(btnadd);
		
		
	}

}
