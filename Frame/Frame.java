package Frame;
import Entity.*;
import java.lang.*;
import javax.swing.*; 
import javax.swing.table.*;
import java.awt.*; 
import java.awt.event.*; 
import java.io.*; 


public class Frame extends JFrame implements ActionListener, MouseListener
{

	private JPanel panel;
	private JLabel label1, label2, label3, label4, label5, label6, label7, label8, label9;
	private JTextField tf1, tf2;
	private JPasswordField pf1;
	private JButton bt1, bt2, bt3, bt4;
	private ImageIcon img;
	private JRadioButton rb1, rb2;
	private ButtonGroup bg;
	private JCheckBox cb1, cb2, cb3;
	private JComboBox jb;
	private JTextArea ta, ta2;
	private JTable feeTable;

	
	private Color c1,c2;
	private Font f1, f2, f3;
	

	public Frame()
	{

		super("Hostel Management System");
		super.setBounds(600, 200, 800, 800); 
		super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		

		panel = new JPanel();
		panel.setLayout(null);
		c1 = new Color(230, 240, 255);
		c2 = new Color(70, 130, 180);		
		panel.setBackground(c1);
		

		f1 = new Font("Segoe UI", Font.BOLD, 25);
		f2 = new Font("Segoe UI", Font.BOLD, 18); 
		f3 = new Font("Segoe UI", Font.BOLD, 12); 
		
		label1 = new JLabel("ABC Hostel");
		label1.setBounds(310, -15, 240, 70);  
		label1.setFont(f1);
		label1.addMouseListener(this);
		panel.add(label1);
		
		label2 = new JLabel("Name");
		label2.setBounds(10, 40, 150, 40);  
		label2.setFont(f2);
		panel.add(label2);
		
		tf1 = new JTextField();
		tf1.setBounds(150, 45, 150, 30);  
		tf1.setFont(f2);
		panel.add(tf1);
		
		label9 = new JLabel("Mobile");
		label9.setBounds(10, 90, 150, 40);  
		label9.setFont(f2);
		panel.add(label9);
		
		tf2 = new JTextField();
		tf2.setBounds(150, 95, 150, 30);  
		tf2.setFont(f2);
		panel.add(tf2);
		
		label5 = new JLabel("Gender");
		label5.setBounds(10, 140, 150, 40);  
		label5.setFont(f2);
		panel.add(label5);
		
		rb1 = new JRadioButton("Male");
		rb1.setBounds(150, 145, 100, 30);  
		rb1.setFont(f2);
		panel.add(rb1);
		
		rb2 = new JRadioButton("Female");
		rb2.setBounds(280, 145, 100, 30);  
		rb2.setFont(f2);
		panel.add(rb2);
		
		bg = new ButtonGroup();
		bg.add(rb1);
		bg.add(rb2);
		
		label6 = new JLabel("Facilities");
		label6.setBounds(10, 190, 150, 40);  
		label6.setFont(f2);
		panel.add(label6);
		
		cb1 = new JCheckBox("Wi-Fi");
		cb1.setBounds(150, 195, 120, 30);  
		cb1.setFont(f2);
		panel.add(cb1);
		
		cb2 = new JCheckBox("Meal");
		cb2.setBounds(150, 245, 120, 30);  
		cb2.setFont(f2);
		panel.add(cb2);
		
		cb3 = new JCheckBox("Laundry");
		cb3.setBounds(150, 295, 120, 30);  
		cb3.setFont(f2);
		panel.add(cb3);
		
		label7 = new JLabel("Room Type");
		label7.setBounds(10, 340, 150, 40);  
		label7.setFont(f2);
		panel.add(label7);
		
		String items[] = new String[] {"", "Single", "Double", "Shared"};
		jb = new JComboBox(items);
		jb.setBounds(150, 345, 150, 30);  
		jb.setFont(f2);
		jb.setForeground(Color.BLUE);
		panel.add(jb);
		
		label3 = new JLabel("Password");
		label3.setBounds(10, 390, 150, 40);  
		label3.setFont(f2);
		panel.add(label3);
		
		pf1 = new JPasswordField();
		pf1.setBounds(150, 395, 150, 30);  
		pf1.setFont(f2);
		pf1.setEchoChar('*');
		pf1.addActionListener(this);
		panel.add(pf1);
		
		bt1 = new JButton("Show");
		bt1.setBounds(330, 395, 100, 30);  
		bt1.setFont(f2);
		bt1.setBackground(c2);
		bt1.setForeground(Color.WHITE);
		bt1.addActionListener(this);
		panel.add(bt1);
		
		label8 = new JLabel("Address");
		label8.setBounds(10, 500, 150, 40);  
		label8.setFont(f2);
		label8.addMouseListener(this);
		panel.add(label8);
		
		ta = new JTextArea();
		ta.setBounds(150, 500, 220, 100);  
		ta.setFont(f2);
		panel.add(ta);
		
		ta2 = new JTextArea();
		JScrollPane scroll = new JScrollPane(ta2);
		scroll.setBounds(400, 500, 330, 200);  
		ta2.setFont(f2);
		panel.add(scroll);
		
		String[] feeColumns = {"Month", "Fee"};
		Object[][] feeData = {
			{"January", 9500},
			{"February", 3500},
			{"March", 3500},
			{"April", 3500},
			{"May", 3500},
			{"June", 3500},
			{"July", 4500},
			{"August", 3500},
			{"September", 3500},
			{"October", 3500},
			{"November", 3500},
			{"December", 3500}
		};

		JTable feeTable = new JTable(feeData, feeColumns);
		JTableHeader header = feeTable.getTableHeader();
		header.setBounds(500, 220, 150, 30);
		feeTable.setFont(f3);
		panel.add(header);		
		feeTable.setBounds(500, 250, 150, 190);
		panel.add(feeTable);


		
		bt2 = new JButton("Submit");
		bt2.setBounds(180, 630, 150, 30);  
		bt2.setFont(f2);
		bt2.setBackground(c2);
		bt2.setForeground(Color.WHITE);
		bt2.addMouseListener(this);
		bt2.addActionListener(this);
		panel.add(bt2);
		
		bt3 = new JButton("Exit");
		bt3.setBounds(100, 680, 150, 30);  
		bt3.setFont(f2);
		bt3.setForeground(Color.WHITE);		
		bt3.setBackground(c2);
		bt3.addActionListener(this);
		panel.add(bt3);
		
		bt4 = new JButton("Delete All");
		bt4.setBounds(15, 630, 150, 30);  
		bt4.setFont(f2);
		bt4.setBackground(c2);
		bt4.setForeground(Color.WHITE);
		bt4.addActionListener(this);
		bt4.addMouseListener(this);
		panel.add(bt4);
		

		
		img = new ImageIcon("Picture\\Logo.png");
		label4 = new JLabel(img);
		label4.setBounds(500, 50, 150, 150);  
		panel.add(label4);
			

		super.add(panel);
	}
	

	public void actionPerformed(ActionEvent ae)
	{
		if(ae.getSource() == bt1)
		{
			pf1.setEchoChar((char)0);
		}
		else if(ae.getSource() == bt3)
		{
			System.exit(0);
		}
		else if(ae.getSource() == bt2)
		{
			String s1, s2, s3, s4, s5, s6,s7;
			s1 = tf1.getText();
			s7 = tf2.getText();
			s2 = pf1.getText();
			
			if(rb1.isSelected())
			{
				s3 = rb1.getText();
			}
			else if(rb2.isSelected())
			{
				s3 = rb2.getText();
			}
			else 
			{
				s3 = "Others";
			}
			
			if(cb1.isSelected() && cb2.isSelected() && cb3.isSelected())
			{
				s4 = cb1.getText()+" "+cb2.getText()+" "+cb3.getText();
			}
			else if(cb1.isSelected() && cb2.isSelected())
			{
				s4 = cb1.getText()+" "+cb2.getText();
			}
			else if(cb1.isSelected() && cb3.isSelected())
			{
				s4 = cb1.getText()+" "+cb3.getText();
			}
			else if(cb2.isSelected() && cb3.isSelected())
			{
				s4 = cb2.getText()+" "+cb3.getText();
			}
			else if(cb1.isSelected())
			{
				s4 = cb1.getText();
			}
			else if(cb2.isSelected())
			{
				s4 = cb2.getText();
			}
			else if(cb3.isSelected())
			{
				s4 = cb3.getText();
			}
			else 
			{
				s4 = "";
			}
			
			s5 = jb.getSelectedItem().toString();
			s6 = ta.getText();
			
			
			if(s1.isEmpty() || s2.isEmpty() || s3.isEmpty() || s4.isEmpty() || s5.isEmpty() || s6.isEmpty() || s7.isEmpty())
			{
				JOptionPane.showMessageDialog(this,"Please fill up all the information");
			}
			else
			{
				User obj1 = new User(s1, s2, s3, s4, s5, s6,s7);
				obj1.insertInfo();
				JOptionPane.showMessageDialog(this,"Thank You for filling up the Form");
				showInfo();
			}
		}
	}
	

	public void mouseClicked(MouseEvent me) 
	{

		if(me.getSource() == label1)
		{
			label1.setText("Admission Form");
		}
		
		if(me.getSource() == bt4)
		{
			deleteInfo();
		}
		
	}
	public void mousePressed(MouseEvent me) 
	{
		if(me.getSource() == label8)
		{
			label8.setText("Permanent");
		}
	}
	public void mouseReleased(MouseEvent me) 
	{
		if(me.getSource() == label8)
		{
			label8.setText("Address");
		}
	}
	public void mouseEntered(MouseEvent me) 
	{
		if(me.getSource() == bt2)
		{
			bt2.setBackground(Color.BLUE);
			bt2.setForeground(Color.WHITE);
		}
	}
	public void mouseExited(MouseEvent me) 
	{
		if(me.getSource() == bt2)
		{
			bt2.setBackground(c2);
			bt2.setForeground(Color.WHITE);
		}
	}
	
	private void deleteInfo() 
	{
    try {
        File file = new File("./Data/userdata.txt");

        if (file.exists()) {
            file.delete();
            ta2.setText("");
            JOptionPane.showMessageDialog(this, "Data deleted successfully");
        } else {
            JOptionPane.showMessageDialog(this, "No data file found");
        }

    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Delete failed");
    }
}
	
	private void showInfo()
	{
		try 
		{
			File file = new File("./Data/userdata.txt");
			if(file.exists())
			{
				FileReader fr = new FileReader(file); 
				BufferedReader br = new BufferedReader(fr); 
				
				String line;
				while((line = br.readLine()) != null)
				{
					ta2.append(line+"\n");
				}
				br.close();
			}
		}
		catch(IOException ioe)
		{
			ioe.printStackTrace();
			JOptionPane.showMessageDialog(this,"Error occcurs");
		}
	}
}