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

public class AddWindow extends JFrame {

	private JPanel contentPane;
	private JTextField textFieldstuid;
	private JTextField textFieldsname;
	private JTextField textFieldpass;
	private JTextField textFieldaddr;
	private JTextField textFieldmob;
	private JTextField textFielddorm;
	private JLabel lblNewLabel_5;
	private JTextField textFieldres;
	private JButton btnadd;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AddWindow frame = new AddWindow();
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
	public AddWindow() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 264);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(null);
		setContentPane(contentPane);
		
		JLabel lblNewLabel = new JLabel("\u5B66\u53F7");
		lblNewLabel.setBounds(28, 15, 36, 21);
		contentPane.add(lblNewLabel);
		
		textFieldstuid = new JTextField();
		textFieldstuid.setBounds(72, 12, 96, 27);
		contentPane.add(textFieldstuid);
		textFieldstuid.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("\u59D3\u540D");
		lblNewLabel_1.setBounds(28, 66, 36, 21);
		contentPane.add(lblNewLabel_1);
		
		textFieldsname = new JTextField();
		textFieldsname.setBounds(72, 63, 96, 27);
		contentPane.add(textFieldsname);
		textFieldsname.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("\u5BC6\u7801");
		lblNewLabel_2.setBounds(28, 116, 36, 21);
		contentPane.add(lblNewLabel_2);
		
		textFieldpass = new JTextField();
		textFieldpass.setBounds(72, 113, 96, 27);
		contentPane.add(textFieldpass);
		textFieldpass.setColumns(10);
		
		JLabel lblNewLabel_2_1 = new JLabel("\u7C4D\u8D2F");
		lblNewLabel_2_1.setBounds(28, 165, 36, 21);
		contentPane.add(lblNewLabel_2_1);
		
		textFieldaddr = new JTextField();
		textFieldaddr.setBounds(72, 162, 96, 27);
		contentPane.add(textFieldaddr);
		textFieldaddr.setColumns(10);
		
		JLabel lblNewLabel_3 = new JLabel("\u624B\u673A\u53F7");
		lblNewLabel_3.setBounds(224, 15, 54, 21);
		contentPane.add(lblNewLabel_3);
		
		textFieldmob = new JTextField();
		textFieldmob.setBounds(293, 12, 96, 27);
		contentPane.add(textFieldmob);
		textFieldmob.setColumns(10);
		
		JLabel lblNewLabel_4 = new JLabel("\u5BBF\u820D\u53F7");
		lblNewLabel_4.setBounds(224, 66, 81, 21);
		contentPane.add(lblNewLabel_4);
		
		textFielddorm = new JTextField();
		textFielddorm.setBounds(293, 63, 96, 27);
		contentPane.add(textFielddorm);
		textFielddorm.setColumns(10);
		
		lblNewLabel_5 = new JLabel("\u6210\u7EE9");
		lblNewLabel_5.setBounds(224, 116, 81, 21);
		contentPane.add(lblNewLabel_5);
		
		textFieldres = new JTextField();
		textFieldres.setBounds(293, 113, 96, 27);
		contentPane.add(textFieldres);
		textFieldres.setColumns(10);
		
		btnadd = new JButton("\u6DFB\u52A0");
		btnadd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String sql="insert into student(stuid,sname,spassword,address,mobile,dorm,sresult) values("
			               +textFieldstuid.getText()+",\'"+textFieldsname.getText()+"\',\'"+textFieldpass.getText()+"\',\'"
			               +textFieldaddr.getText()+"\',"+textFieldmob.getText()+",\'"+textFielddorm.getText()+"\',"
			               +textFieldres.getText()+")";
				String passb=null;
				Connection conn=null;
				Statement stmt=null;
				ResultSet rs=null;
				try {
					conn=jdbcUtils.GetConnection();
					stmt=conn.createStatement();
					rs=stmt.executeQuery(sql);
					JOptionPane.showMessageDialog(null, "添加成功", "添加",JOptionPane.INFORMATION_MESSAGE);
				} catch (Exception ex) {
					ex.printStackTrace();
					JOptionPane.showMessageDialog(null, "添加失败", "添加",JOptionPane.ERROR_MESSAGE);
				} finally {
					jdbcUtils.closeResource(conn, stmt, rs);
				}
			}
		});
		btnadd.setBounds(248, 161, 123, 29);
		contentPane.add(btnadd);
	}
		
}
