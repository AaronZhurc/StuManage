import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JMenuBar;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;

public class CtrlWindow extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CtrlWindow frame = new CtrlWindow();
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
	public CtrlWindow() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(null);
		setContentPane(contentPane);
		
		JLabel lbl = new JLabel("\u6210\u7EE9\u67E5\u8BE2\u4FE1\u606F\u5728\u6B64\u5904\u663E\u793A");
		lbl.setBounds(15, 46, 398, 21);
		contentPane.add(lbl);
		
		JLabel lbl_1 = new JLabel("");
		lbl_1.setBounds(15, 82, 398, 21);
		contentPane.add(lbl_1);
		
		JLabel lbl_2 = new JLabel("");
		lbl_2.setBounds(15, 118, 398, 21);
		contentPane.add(lbl_2);
		
		JLabel lbl_3 = new JLabel("");
		lbl_3.setBounds(15, 154, 398, 21);
		contentPane.add(lbl_3);
		
		JLabel lbl_4 = new JLabel("");
		lbl_4.setBounds(15, 190, 398, 21);
		contentPane.add(lbl_4);
		
		JMenuBar menuBar = new JMenuBar();
		menuBar.setBounds(0, 0, 428, 31);
		contentPane.add(menuBar);
		JMenu menuStuInfo =new JMenu("学生信息");
		JMenu menuScoInq =new JMenu("成绩查询");
		menuBar.add(menuStuInfo);
		menuBar.add(menuScoInq);
		JMenuItem itemShowAll=new JMenuItem("显示所有 删除 修改");
		itemShowAll.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ShowAllWindow saw=new ShowAllWindow();
				saw.setVisible(true);
			}
		});
		JMenuItem itemAddStu=new JMenuItem("增加学生信息");
		itemAddStu.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AddWindow add=new AddWindow();
				add.setVisible(true);
			}
		});
		JMenuItem itemSeaStu=new JMenuItem("查询学生信息");
		itemSeaStu.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				SeaWindow sea=new SeaWindow();
				sea.setVisible(true);
			}
		});
		menuStuInfo.add(itemShowAll);
		menuStuInfo.add(itemAddStu);
		menuStuInfo.add(itemSeaStu);
		JMenuItem itemAveSco=new JMenuItem("平均成绩");
		itemAveSco.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String sql="select avg(sresult) from student";
				Connection conn=null;
				Statement stmt=null;
				ResultSet rs=null;
				try {
					conn=jdbcUtils.GetConnection();
					stmt=conn.createStatement();
					rs=stmt.executeQuery(sql);
					while(rs.next()) {
						lbl.setText("平均成绩"+String.format("%.2f", Double.parseDouble(rs.getString("avg(sresult)"))));
					}
				} catch (Exception ex) {
					ex.printStackTrace();
				} finally {
					jdbcUtils.closeResource(conn, stmt, rs);
				}
			}
		});
		JMenuItem itemScoStat=new JMenuItem("成绩统计");
		itemScoStat.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String sql="select count(stuid) from student";
				Connection conn=null;
				Statement stmt=null;
				ResultSet rs=null;
				try {
					conn=jdbcUtils.GetConnection();
					stmt=conn.createStatement();
					rs=stmt.executeQuery(sql);
					while(rs.next()) {
						lbl.setText("总人数:"+rs.getString("count(stuid)"));
					}
					sql="select count(sresult) from student where sresult between 100 and 90 or sresult=100";
					rs=stmt.executeQuery(sql);
					while(rs.next()) {
						lbl_1.setText("优:"+rs.getString("count(sresult)"));
					}
					sql="select count(sresult) from student where sresult between 70 and 90";
					rs=stmt.executeQuery(sql);
					while(rs.next()) {
						lbl_2.setText("良:"+rs.getString("count(sresult)"));
					}
					sql="select count(sresult) from student where sresult between 60 and 70";
					rs=stmt.executeQuery(sql);
					while(rs.next()) {
						lbl_3.setText("中:"+rs.getString("count(sresult)"));
					}
					sql="select count(sresult) from student where sresult<60";
					rs=stmt.executeQuery(sql);
					while(rs.next()) {
						lbl_4.setText("差:"+rs.getString("count(sresult)"));
					}
				} catch (Exception ex) {
					ex.printStackTrace();
				} finally {
					jdbcUtils.closeResource(conn, stmt, rs);
				}
			}
		});
		menuScoInq.add(itemAveSco);
		menuScoInq.add(itemScoStat);
		

	}
}
