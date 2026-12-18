import java.sql.*;
import javax.swing.JFrame;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
public class Miniproject extends JFrame implements ActionListener
{
	JTextField txtRoll,txtName,txtM1,txtM2,txtM3,txtM4,txtM5,txtPer;
	JLabel lblRoll,lblName,lblM1,lblM2,lblM3,lblM4,lblM5,lblPer,lblHead,lbl;
	JTextArea txtres;
	JButton btnAdd,btnDisplay,btnUpdate,btnDelete,btnSearch,btnReset;
	Miniproject()
	{
		setTitle("JDBC Program");
		lblHead=new JLabel("Student Information",JLabel.CENTER);
		lblHead.setBackground(Color.RED);
		lblHead.setBounds(50,5,300,40);
		add(lblHead);
		
		lblRoll=new JLabel("Roll");
		lblRoll.setBounds(50,50,100,40);
		add(lblRoll);
		
		txtRoll=new JTextField();
		txtRoll.setBounds(150,50,150,40);
		add(txtRoll);
		
		lblName=new JLabel("Name");
		lblName.setBounds(50,100,100,40);
		add(lblName);
		
		txtName=new JTextField();
		txtName.setBounds(150,100,150,40);
		add(txtName);
		
		lblM1=new JLabel("Marks 1");
		lblM1.setBounds(50,150,100,40);
		add(lblM1);
		
		txtM1=new JTextField();
		txtM1.setBounds(150,150,150,40);
		add(txtM1);
		
		lblM2=new JLabel("Marks 2");
		lblM2.setBounds(50,200,100,40);
		add(lblM2);
		
		txtM2=new JTextField();
		txtM2.setBounds(150,200,150,40);
		add(txtM2);
		
		lblM3=new JLabel("Marks 3");
		lblM3.setBounds(50,250,100,40);
		add(lblM3);
		
		txtM3=new JTextField();
		txtM3.setBounds(150,250,150,40);
		add(txtM3);
		
		lblM4=new JLabel("Marks 4");
		lblM4.setBounds(50,300,100,40);
		add(lblM4);
		
		txtM4=new JTextField();
		txtM4.setBounds(150,300,150,40);
		add(txtM4);
		
		lblM5=new JLabel("Marks 5");
		lblM5.setBounds(50,350,100,40);
		add(lblM5);
		
		txtM5=new JTextField();
		txtM5.setBounds(150,350,150,40);
		add(txtM5);
		
		lblPer=new JLabel("Percentage");
		lblPer.setBounds(50,400,100,40);
		add(lblPer);
		
		txtPer=new JTextField();
		txtPer.setBounds(150,400,150,40);
		add(txtPer);
		
		btnAdd=new JButton("Add");
		btnAdd.setBounds(150,450,100,40);
		add(btnAdd);
		
		btnDisplay=new JButton("Display");
		btnDisplay.setBounds(250,450,100,40);
		add(btnDisplay);
		
		btnSearch=new JButton("Search");
		btnSearch.setBounds(350,450,100,40);
		add(btnSearch);
		
		btnUpdate=new JButton("Update");
		btnUpdate.setBounds(450,450,100,40);
		add(btnUpdate);
		
		btnDelete=new JButton("Delete");
		btnDelete.setBounds(550,450,100,40);
		add(btnDelete);
		
		btnReset=new JButton("Reset");
		btnReset.setBounds(650,450,100,40);
		add(btnReset);
		
		txtres=new JTextArea(20,50);
		txtres.setBounds(50,500,800,400);
		add(txtres);
		
		lbl=new JLabel();
		lbl.setBounds(50,550,100,40);
		add(lbl);
		
		setLayout(null);
		setSize(500,500);
		setVisible(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		btnAdd.addActionListener(this);
		btnDisplay.addActionListener(this);
		btnSearch.addActionListener(this);
		btnUpdate.addActionListener(this);
		btnDelete.addActionListener(this);
		btnReset.addActionListener(this);
	}
	public void actionPerformed(ActionEvent e)
	{
		if(e.getSource()==btnAdd)
		{
			add();
		}
		else if(e.getSource()==btnDisplay)
		{
			display();
		}
		else if(e.getSource()==btnSearch)
		{
			search();
		}
		else if(e.getSource()==btnUpdate)
		{
			update();
		}
		else if(e.getSource()==btnDelete)
		{
			delete();
		}
		else if(e.getSource()==btnReset)
		{
			reset();
		}
	}
	
	void reset()
	{
		txtRoll.setText("");
		txtName.setText("");
		txtM1.setText("");
		txtM2.setText("");
		txtM3.setText("");
		txtM4.setText("");
		txtM5.setText("");
		txtPer.setText("");
		txtres.setText("");
	}
	
	void add()
	{
		String driverString="com.mysql.cj.jdbc.Driver";
		String dbURL="jdbc:mysql://localhost/JDBC?characterEncoding=utf8";
		String user="root";
		String password="Hema";
		Connection con;
		PreparedStatement stmt;
		ResultSet res;
		try
		{
			Class.forName(driverString);
			con=DriverManager.getConnection(dbURL,user,password);
			
			int roll=Integer.parseInt(txtRoll.getText());
			String name=txtName.getText();
			int M1=Integer.parseInt(txtM1.getText());
			int M2=Integer.parseInt(txtM2.getText());
			int M3=Integer.parseInt(txtM3.getText());
			int M4=Integer.parseInt(txtM4.getText());
			int M5=Integer.parseInt(txtM5.getText());
			float Per=(M1+M2+M3+M4+M5)/5;
			txtPer.setText(""+Per);
			
			String query="insert into STUDENT values(?,?,?,?,?,?,?,?)"; 
			stmt=con.prepareStatement(query);
				stmt.setInt(1,roll);
				stmt.setString(2,name);
				stmt.setInt(3,M1);
				stmt.setInt(4,M2);
				stmt.setInt(5,M3);
				stmt.setInt(6,M4);
				stmt.setInt(7,M5);
				stmt.setFloat(8,Per);
			int x=stmt.executeUpdate();
			if(x!=0)
			{
				JOptionPane.showMessageDialog(null,"Record Added Successfully");
			}
			display();
			stmt.close();
			con.close();
		}
		catch(Exception e)
		{
			JOptionPane.showMessageDialog(null,e.getMessage());
		}
	}
	
	void display()
	{
		String driverString="com.mysql.cj.jdbc.Driver";
		String dbURL="jdbc:mysql://localhost/JDBC?characterEncoding=utf8";
		String user="root";
		String password="Hema";
		Connection con;
		PreparedStatement stmt=null;
		ResultSet res;
		try
		{
			Class.forName(driverString);
			con=DriverManager.getConnection(dbURL,user,password);
			String query="select * from STUDENT";
			stmt=con.prepareStatement(query);
			res=stmt.executeQuery();
			txtres.setText("\n\t Student Information ");
			txtres.append("\n\t --------------------------------------------------");
			txtres.append("\n\t Roll\tName\tM1\tM2\tM3\tM3\tM4\tM5\tPer");
			txtres.append("\n\t --------------------------------------------------");
			while(res.next())
			{
				int roll=res.getInt("roll");
				String name=res.getString("name");
				int M1=res.getInt("m1");
				int M2=res.getInt("m2");
				int M3=res.getInt("m3");
				int M4=res.getInt("m4");
				int M5=res.getInt("m5");
				float Per=res.getFloat("per");
				txtres.append("\n\t "+roll+"\t"+name+"\t"+M1+"\t"+M2+"\t"+M3+"\t"+M4+"\t"+M5+"\t"+Per+" "); 
			}
			txtres.append("\n\t --------------------------------------------------");
			res.close();
			stmt.close();
			con.close();
		}
		catch(Exception e)
		{
			JOptionPane.showMessageDialog(null,e.toString());
		}
	}
	
	void search()
	{
		String driverString="com.mysql.cj.jdbc.Driver";
		String dbURL="jdbc:mysql://localhost/JDBC?characterEncoding=utf8";
		String user="root";
		String password="Hema";
		Connection con;
		PreparedStatement stmt=null;
		ResultSet res;
		try
		{
			Class.forName(driverString);
			con=DriverManager.getConnection(dbURL,user,password);
			String query="select * from STUDENT where roll=?";
			stmt=con.prepareStatement(query);
			int r=Integer.parseInt(txtRoll.getText());
			stmt.setInt(1,r);
			res=stmt.executeQuery();
			txtres.setText("\n\t Student Information");
			txtres.append("\n\t --------------------------------------------------");
			txtres.append("\n\t Roll\tName\tM1\tM2\tM3\tM3\tM4\tM5\tPer");
			txtres.append("\n\t --------------------------------------------------");
			while(res.next())
			{
				int roll=res.getInt("roll");
				String name=res.getString("name");
				int M1=res.getInt("m1");
				int M2=res.getInt("m2");
				int M3=res.getInt("m3");
				int M4=res.getInt("m4");
				int M5=res.getInt("m5");
				float Per=res.getFloat("per");
				txtres.append("\n\t "+roll+"\t"+name+"\t"+M1+"\t"+M2+"\t"+M3+"\t"+M4+"\t"+M5+"\t"+Per+" "); 
				txtName.setText(name);
				txtM1.setText(""+M1);
				txtM2.setText(""+M2);
				txtM3.setText(""+M3);
				txtM4.setText(""+M4);
				txtM5.setText(""+M5);
				txtPer.setText(""+Per);
			}
			txtres.append("\n\t --------------------------------------------------");
			res.close();
			stmt.close();
			con.close();
		}
		catch(Exception e)
		{
			JOptionPane.showMessageDialog(null,e.toString());
		}
	}
	
	void update()
	{
		String driverString="com.mysql.cj.jdbc.Driver";
		String dbURL="jdbc:mysql://localhost/JDBC?characterEncoding=utf8";
		String user="root";
		String password="Hema";
		Connection con;
		PreparedStatement stmt;
		ResultSet res;
		try
		{
			Class.forName(driverString);
			con=DriverManager.getConnection(dbURL,user,password);
			int roll=Integer.parseInt(txtRoll.getText());
			String name=txtName.getText();
			int M1=Integer.parseInt(txtM1.getText());
			int M2=Integer.parseInt(txtM2.getText());
			int M3=Integer.parseInt(txtM3.getText());
			int M4=Integer.parseInt(txtM4.getText());
			int M5=Integer.parseInt(txtM5.getText());
			float Per=(M1+M2+M3+M4+M5)/5;
			txtPer.setText(""+Per);
			String query="update STUDENT set name=?,m1=?,m2=?,m3=?,m4=?,m5=? where roll=?";
			stmt=con.prepareStatement(query);
			stmt.setString(1,name);
			stmt.setInt(2,M1);
			stmt.setInt(3,M2);
			stmt.setInt(4,M3);
			stmt.setInt(5,M4);
			stmt.setInt(6,M5);
			stmt.setFloat(7,Per);
			stmt.setInt(8,roll);
			int x=stmt.executeUpdate();
			if(x!=0)
			{
				JOptionPane.showMessageDialog(null,"Record Updated Successfully");
			}
			display();
			stmt.close();
			con.close();
		}
		catch(Exception e)
		{
			JOptionPane.showMessageDialog(null,e.toString());
		}
	}
	void delete()
	{
		String driverString="com.mysql.cj.jdbc.Driver";
		String dbURL="jdbc:mysql://localhost/JDBC?characterEncoding=utf8";
		String user="root";
		String password="Hema";
		Connection con;
		PreparedStatement stmt=null;
		ResultSet res;
		try
		{
			Class.forName(driverString);
			con=DriverManager.getConnection(dbURL,user,password);
			String query="delete from STUDENT where roll=?";
			stmt=con.prepareStatement(query);
			int roll=Integer.parseInt(txtRoll.getText());
			stmt.setInt(1,roll);
			int x=stmt.executeUpdate();
			if(x!=0)
			{
				JOptionPane.showMessageDialog(null,"Record Deleted Successfully");
			}
			reset();
			display();
			stmt.close();
			con.close();
		}
		catch(Exception e)
		{
			JOptionPane.showMessageDialog(null,e.toString());
		}
	}
	public static void main(String args[])
	{
		try
		{
			Miniproject obj=new Miniproject();
		}
		catch(Exception e)
		{
			System.out.println("\n\t Exception Occurred"+e);
		}
	}
}
