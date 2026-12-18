import javax.swing.*;
import java.awt.Color;
import java.sql.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
public class miniproject extends JFrame implements ActionListener
{
    JTextField txtroll,txtname,txtm1,txtm2,txtm3,txtm4,txtm5,txtper;
    JLabel lblroll,lblname,lblm1,lblm2,lblm3,lblm4,lblm5,lblper,lblhead,lbl;
    JTextArea txtres;
    JButton btnadd,btndisplay,btnUpdate,btnDelete,btnsearch,btnReset;
	miniproject()
	{
		setTitle("Implementation of JDBC Program");
        lblhead=new JLabel("Student Information",JLabel.CENTER);
        lblhead.setBackground(Color.RED);
        lblhead.setBounds(50,5,300,40);
        add(lblhead);
        
        lblroll=new JLabel("Roll:");
        lblroll.setBounds(50,50,100,40);
        add(lblroll);

        txtroll=new JTextField();
        txtroll.setBounds(150,50,150,40);
        add(txtroll);

        lblname=new JLabel("Name:");
        lblname.setBounds(50,100,100,40);
        add(lblname);

        txtname=new JTextField();
        txtname.setBounds(150,100,150,40);
        add(txtname);

        lblm1=new JLabel("Mark 1:");
        lblm1.setBounds(50,150,100,40);
        add(lblm1);

        txtm1=new JTextField();
        txtm1.setBounds(150,150,150,40);
        add(txtm1);

        lblm2=new JLabel("Mark 2:");
        lblm2.setBounds(50,200,100,40);
        add(lblm2);

        txtm2=new JTextField();
        txtm2.setBounds(150,200,150,40);
        add(txtm2);

        lblm3=new JLabel("Mark 3:");
        lblm3.setBounds(50,250,100,40);
        add(lblm3);

        txtm3=new JTextField();
        txtm3.setBounds(150,250,150,40);
        add(txtm3);

        lblm4=new JLabel("Mark 4:");
        lblm4.setBounds(50,300,100,40);
        add(lblm4);

        txtm4=new JTextField();
        txtm4.setBounds(150,300,150,40);
        add(txtm4);

        lblm5=new JLabel("Mark 5:");
        lblm5.setBounds(50,350,100,40);
        add(lblm5);

        txtm5=new JTextField();
        txtm5.setBounds(150,350,150,40);
        add(txtm5);

        lblper=new JLabel("Percentage:");
        lblper.setBounds(50,400,100,40);
        add(lblper);

        txtper=new JTextField();
        txtper.setBounds(150,400,150,40);
        add(txtper);

        btnadd=new JButton("Add");
        btnadd.setBounds(150,450,100,40);
        add(btnadd);

        btndisplay=new JButton("Display");
        btndisplay.setBounds(250,450,100,40);
        add(btndisplay);

        btnsearch=new JButton("Search");
        btnsearch.setBounds(350,450,100,40);
        add(btnsearch);

        btnUpdate=new JButton("Update");
        btnUpdate.setBounds(350,450,100,40);
        add(btnUpdate);

        btnDelete=new JButton("Delete");
        btnDelete.setBounds(350,450,100,40);
        add(btnDelete);

        btnReset=new JButton("Reset");
        btnReset.setBounds(350,450,100,40);
        add(btnReset);

        txtres=new JTextArea(20,50);
        txtres.setBounds(50,500,800,400);
        add(txtres);

        lbl=new JLabel();
        lbl.setBounds(50,550,100,40);
        add(lbl);

		setSize(500,500);
		setVisible(true);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
        btnadd.addActionListener(this);
        btndisplay.addActionListener(this);
        btnsearch.addActionListener(this);
        btnUpdate.addActionListener(this);
        btnDelete.addActionListener(this);
        btnReset.addActionListener(this);
	}
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource()==btnadd)
        {
            add();
        }
        else if(e.getSource()==btndisplay)
        {
            display();
        }
        else if(e.getSource()==btnsearch)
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
        txtroll.setText("");
        txtname.setText("");
        txtm1.setText("");
        txtm2.setText("");
        txtm3.setText("");
        txtm4.setText("");
        txtm5.setText("");
        txtper.setText("");
        txtres.setText("");
    }
    void add()
    {
        String driverString = "com.mysql.jdbc.Driver";
        String dbURL = "jdbc:mysql://localhost/JDBC?characterEncoding=utf8";
        String user = "root";
        String password = "Hema";

        Connection con;
        Statement stmt;
        ResultSet res;

        try
        {
            Class.forName(driverString);

            con = DriverManager.getConnection(dbURL, user, password);

            int roll = Integer.parseInt(txtroll.getText());
            String name = txtname.getText();
            int M1 = Integer.parseInt(txtm1.getText());
            int M2 = Integer.parseInt(txtm2.getText());
            int M3 = Integer.parseInt(txtm3.getText());
            int M4 = Integer.parseInt(txtm4.getText());
            int M5 = Integer.parseInt(txtm5.getText());

            float Per = (M1 + M2 + M3 + M4 + M5) / 5;
            txtper.setText("" + Per);

            String query = "insert into STUDENT(roll, name, M1, M2, M3, M4, M5, per) values("
                    + roll + ", '" + name + "', "
                    + M1 + ", " + M2 + ", " + M3 + ", "
                    + M4 + ", " + M5 + ", " + Per + ")";

            stmt = con.createStatement();
            int x = stmt.executeUpdate(query);

            if (x != 0)
            {
                JOptionPane.showMessageDialog(null, "Record Added Successfully !");
            }

            display();
            stmt.close();
            con.close();
            }
            catch (Exception e)
            {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
        }

        void display()
        {
            String driverString = "com.mysql.jdbc.Driver";
            String dbURL = "jdbc:mysql://localhost/JDBC?characterEncoding=utf8";
            String user = "root";
            String password = "Hema";

            Connection con;
            Statement stmt = null;
            ResultSet res;

            try
            {
                Class.forName(driverString);
                con = DriverManager.getConnection(dbURL, user, password);

                String query = "select * from STUDENT";
                stmt = con.createStatement();
                res = stmt.executeQuery(query);

                txtres.setText("\n\t Student Information ");

                txtres.append("\n\t----------------------------------------------");
                txtres.append("\n\t| Roll\tName\tM1\tM2\tM3\tM4\tM5\tPer |");
                txtres.append("\n\t----------------------------------------------");

                while (res.next())
                {
                    int roll = res.getInt("roll");
                    String name = res.getString("name");
                    int M1 = res.getInt("m1");
                    int M2 = res.getInt("m2");
                    int M3 = res.getInt("m3");
                    int M4 = res.getInt("m4");
                    int M5 = res.getInt("m5");
                    float Per = res.getFloat("per");

                    txtres.append("\n\t| " + roll + "\t" + name + "\t" + M1 + "\t" + M2 +
                                "\t" + M3 + "\t" + M4 + "\t" + M5 + "\t" + Per + " |");
                }

                txtres.append("\n\t----------------------------------------------");
                res.close();
                stmt.close();
                con.close();
            }
            catch (Exception e)
            {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }           
        }
        void search()
        {
            String driverString = "com.mysql.jdbc.Driver";
            String dbURL = "jdbc:mysql://localhost/JDBC?characterEncoding=utf8";
            String user = "root";
            String password = "Hema";

            Connection con;
            Statement stmt = null;
            ResultSet res;

            try
            {
                Class.forName(driverString);
                con = DriverManager.getConnection(dbURL, user, password);

                String query = "select * from STUDENT where roll=" 
                            + Integer.parseInt(txtroll.getText());

                stmt = con.createStatement();
                res = stmt.executeQuery(query);

                txtres.setText("\n\t Student Information ");

                txtres.append("\n\t----------------------------------------------");
                txtres.append("\n\t| Roll\tName\tM1\tM2\tM3\tM4\tM5\tPer |");
                txtres.append("\n\t----------------------------------------------");

                while (res.next())
                {
                    int roll = res.getInt("roll");
                    String name = res.getString("name");
                    int M1 = res.getInt("m1");
                    int M2 = res.getInt("m2");
                    int M3 = res.getInt("m3");
                    int M4 = res.getInt("m4");
                    int M5 = res.getInt("m5");
                    float Per = res.getFloat("per");

                    txtres.append("\n\t| " + roll + "\t" + name + "\t" + M1 + "\t" + M2 +
                                "\t" + M3 + "\t" + M4 + "\t" + M5 + "\t" + Per + " |");

                    txtname.setText(name);
                    txtm1.setText("" + M1);
                    txtm2.setText("" + M2);
                    txtm3.setText("" + M3);
                    txtm4.setText("" + M4);
                    txtm5.setText("" + M5);
                    txtper.setText("" + Per);
                }
                    res.close();
                    stmt.close();
                    con.close();
            }
            catch (Exception e)
            {
                JOptionPane.showMessageDialog(null, e.toString());
            }
        }

        void update()
        {
            String driverString = "com.mysql.jdbc.Driver";
            String dbURL = "jdbc:mysql://localhost/JDBC?characterEncoding=utf8";
            String user = "root";
            String password = "Hema";

            Connection con;
            Statement stmt;
            ResultSet res;

            try
            {
                Class.forName(driverString);
                con = DriverManager.getConnection(dbURL, user, password);

                int roll = Integer.parseInt(txtroll.getText());
                String name = txtname.getText();

                int M1 = Integer.parseInt(txtm1.getText());
                int M2 = Integer.parseInt(txtm2.getText());
                int M3 = Integer.parseInt(txtm3.getText());
                int M4 = Integer.parseInt(txtm4.getText());
                int M5 = Integer.parseInt(txtm5.getText());

                float Per = (M1 + M2 + M3 + M4 + M5) / 5;
                txtper.setText("" + Per);

                String query = "update STUDENT set name='" + name +
                            "', M1=" + M1 +
                            ", M2=" + M2 +
                            ", M3=" + M3 +
                            ", M4=" + M4 +
                            ", M5=" + M5 +
                            ", per=" + Per +
                            " where roll=" + roll;

                stmt = con.createStatement();
                int x = stmt.executeUpdate(query);

                if (x != 0)
                {
                    JOptionPane.showMessageDialog(null, "Record Updated Successfully !");
                }

                display();
                stmt.close();
                con.close();
            }
            catch (Exception e)
            {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
        }
        void delete()
        {
            String driverString = "com.mysql.jdbc.Driver";
            String dbURL = "jdbc:mysql://localhost/JDBC?characterEncoding=utf8";
            String user = "root";
            String password = "Hema";

            Connection con;
            Statement stmt = null;
            ResultSet res;

            try
            {
                Class.forName(driverString);

                con = DriverManager.getConnection(dbURL, user, password);

                String query = "delete from STUDENT where roll=" 
                            + Integer.parseInt(txtroll.getText());

                stmt = con.createStatement();
                int x = stmt.executeUpdate(query);

                if (x != 0)
                {
                    JOptionPane.showMessageDialog(null, "Record Deleted Successfully !");
                }

                reset();
                display();

                stmt.close();
                con.close();
            }
            catch (Exception e)
            {
                JOptionPane.showMessageDialog(null, e.toString());
            }
        }
	public static void main(String args[])
	{
		try
		{
			miniproject obj=new miniproject();
		}
		catch(Exception e)
		{
			System.out.print("\n\t Exception occured"+e);
		}
	} 
}
