import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTable;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Vector;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JLabel;

public class ShowAllWindow extends JFrame {

	private JPanel contentPane;
	private JTable table;
	static Vector rowData;
	Vector columnNames;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ShowAllWindow frame = new ShowAllWindow();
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
	public ShowAllWindow() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 881, 599);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(null);
		setContentPane(contentPane);
		
		rowData=new Vector();
		setData();
		
		columnNames=new Vector();
		columnNames.add("—ß∫≈");
		columnNames.add("–’√˚");
		columnNames.add("√‹¬Î");
		columnNames.add("ºÆπ·");
		columnNames.add(" ÷ª˙∫≈");
		columnNames.add("Àﬁ…·∫≈");
		columnNames.add("≥…º®");
		
		table = new JTable(rowData,columnNames);
		table.setBounds(0, 15, 859, 425);
		
		JScrollPane scrollPane = new JScrollPane(table); 
		scrollPane.setBounds(0, 15, 859, 425);
		scrollPane.setViewportView(table); 

		contentPane.add(scrollPane);
		
		JButton btnDelete = new JButton("\u5220\u9664\u9009\u5B9A\u5B66\u751F");
		btnDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				getDeleted(table.getValueAt(table.getSelectedRow(),((DefaultTableModel)table.getModel()).findColumn("—ß∫≈")));
				DefaultTableModel model = (DefaultTableModel) table.getModel();
				model.setRowCount(0);
				setData();
				DefaultTableModel modeln=new DefaultTableModel(rowData,columnNames);
				table.setModel(modeln);
			}
		});
		btnDelete.setBounds(205, 455, 167, 29);
		contentPane.add(btnDelete);
		
		JButton btnModify = new JButton("\u4FEE\u6539\u9009\u5B9A\u5B66\u751F");
		btnModify.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				getChanged(table.getValueAt(table.getSelectedRow(),table.getSelectedColumn()),
						   table.getColumnName(table.getSelectedColumn()),
						   table.getValueAt(table.getSelectedRow(),((DefaultTableModel)table.getModel()).findColumn("—ß∫≈")));
				DefaultTableModel model = (DefaultTableModel) table.getModel();
				model.setRowCount(0);
				setData();
				DefaultTableModel modeln=new DefaultTableModel(rowData,columnNames);
				table.setModel(modeln);
			}
		});
		btnModify.setBounds(468, 455, 167, 29);
		contentPane.add(btnModify);
		
		JLabel lblNewLabel = new JLabel("\u6CE8\uFF1A\u4FEE\u6539\u65F6\u8BF7\u5C06\u5149\u6807\u7F6E\u4E8E\u8981\u4FEE\u6539\u7684\u5355\u5143\u683C\u4E0A\uFF0C\u6B64\u65F6\u4E0D\u5E94\u662F\u7F16\u8F91\u6A21\u5F0F");
		lblNewLabel.setBounds(170, 499, 522, 21);
		contentPane.add(lblNewLabel);
	}
	
	public static void setData() {
		String sql="select * from student";
		String passb=null;
		Connection conn=null;
		Statement stmt=null;
		ResultSet rs=null;
		try {
			conn=jdbcUtils.GetConnection();
			stmt=conn.createStatement();
			rs=stmt.executeQuery(sql);
			while(rs.next()) {
				Vector row=new Vector();
				row.add(rs.getString("stuid"));
				row.add(rs.getString("sname"));
				row.add(rs.getString("spassword"));
				row.add(rs.getString("address"));
				row.add(rs.getString("mobile"));
				row.add(rs.getString("dorm"));
				row.add(rs.getString("sresult"));
				rowData.add(row);
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			jdbcUtils.closeResource(conn, stmt, rs);
		}
	}
	
	public static void getChanged(Object value,String column,Object row) {
		String sql="update student set ";
		switch(column){
		case "√‹¬Î":
			sql+="spassword=\'"+(String)value+"\' where stuid="+(String)row;
			break;
		case "ºÆπ·":
			sql+="address=\'"+(String)value+"\' where stuid="+(String)row;
			break;
		case " ÷ª˙∫≈":
			sql+="mobile="+(String)value+" where stuid="+(String)row;
			break;
		case "Àﬁ…·∫≈":
			sql+="dorm=\'"+(String)value+"\' where stuid="+(String)row;
			break;
		case "≥…º®":
			sql+="sresult="+(String)value+" where stuid="+(String)row;
			break;
		}
		Connection conn=null;
		Statement stmt=null;
		ResultSet rs=null;
		try {
			conn=jdbcUtils.GetConnection();
			stmt=conn.createStatement();
			rs=stmt.executeQuery(sql);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			jdbcUtils.closeResource(conn, stmt, rs);
		}
	}
	
	public static void getDeleted(Object object) {
		String sql="delete from student where stuid="+(String)object;
		Connection conn=null;
		Statement stmt=null;
		ResultSet rs=null;
		try {
			conn=jdbcUtils.GetConnection();
			stmt=conn.createStatement();
			rs=stmt.executeQuery(sql);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			jdbcUtils.closeResource(conn, stmt, rs);
		}
	}
}
