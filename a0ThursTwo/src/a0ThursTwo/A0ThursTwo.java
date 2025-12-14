package a0ThursTwo;

import java.awt.EventQueue;
import java.sql.*;

import javax.swing.JFrame;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.TitledBorder;

import net.proteanit.sql.DbUtils;

import javax.swing.JTextField;
import javax.swing.JButton;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class A0ThursTwo {

	private JFrame frame;
	private JTable table;
	private JTextField txtName;
	private JTextField txtEdition;
	private JTextField txtPrice;
	private JTextField txtBookID;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					A0ThursTwo window = new A0ThursTwo();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public A0ThursTwo() {
		initialize();
		Connect(); 
		table_load();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	Connection con; 
	PreparedStatement pst; 
	ResultSet rs;
	
	public void Connect() 
    { 
        try { 
            Class.forName("com.mysql.cj.jdbc.Driver"); 
con = DriverManager.getConnection("jdbc:mysql://localhost/mydb","sem3","Bingo@123"); 
        } 
        catch (ClassNotFoundException ex) 
        { 
          ex.printStackTrace(); 
        } 
        catch (SQLException ex) 
        { 
            ex.printStackTrace(); 
        } 
  
    }
	
	 public void table_load() 
     { 
      try  
      { 
      pst = con.prepareStatement("select * from book"); 
      rs = pst.executeQuery(); 
      table.setModel(DbUtils.resultSetToTableModel(rs)); 
  }  
      catch (SQLException e)  
       { 
       e.printStackTrace(); 
    }  
     } 
	
	private void initialize() {
		frame = new JFrame();
		frame.getContentPane().setFont(new Font("Tahoma", Font.BOLD, 25));
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Book Shop");
		lblNewLabel.setBounds(47, 10, 121, 43);
		lblNewLabel.setFont(new Font("Berlin Sans FB", Font.BOLD, 23));
		frame.getContentPane().add(lblNewLabel);
		
		JPanel panel = new JPanel();
		panel.setBounds(10, 48, 203, 93);
		panel.setBorder(new TitledBorder(null, "Registration", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		frame.getContentPane().add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("Book Name");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNewLabel_1.setBounds(10, 21, 61, 15);
		panel.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("Book Edition");
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNewLabel_1_1.setBounds(10, 47, 73, 15);
		panel.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("Price");
		lblNewLabel_1_2.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNewLabel_1_2.setBounds(10, 71, 32, 15);
		panel.add(lblNewLabel_1_2);
		
		txtName = new JTextField();
		txtName.setBounds(97, 20, 96, 19);
		panel.add(txtName);
		txtName.setColumns(10);
		
		txtEdition = new JTextField();
		txtEdition.setColumns(10);
		txtEdition.setBounds(97, 46, 96, 19);
		panel.add(txtEdition);
		
		txtPrice = new JTextField();
		txtPrice.setColumns(10);
		txtPrice.setBounds(97, 70, 96, 19);
		panel.add(txtPrice);
		
		JButton btnInsert = new JButton("Insert");
		btnInsert.addActionListener(new ActionListener() { 
			   public void actionPerformed(ActionEvent e) { 
			    String bname,edition,price; 
			    bname = txtName.getText(); 
			    edition = txtEdition.getText(); 
			    price = txtPrice.getText(); 
			    try { 
			pst = con.prepareStatement("insert into book(Name,Edition,Price)values(?,?,?)"); 
			    pst.setString(1,bname); 
			    pst.setString(2,edition); 
			    pst.setString(3,price); 
			    pst.executeUpdate(); 
			JOptionPane.showMessageDialog(null, "Inserting Record "+txtBookID.getText()+"!"); 
			     
			    table_load(); 
			    txtName.setText(""); 
			    txtEdition.setText(""); 
			    txtPrice.setText(""); 
			    txtName.requestFocus(); 
			       } 
			      
			    catch (SQLException e1) 
			            { 
			    e1.printStackTrace(); 
			     
			   } 
			   } 
			  }); 
		btnInsert.setBounds(10, 151, 59, 21);
		frame.getContentPane().add(btnInsert);
		
		
		
		
		JButton btnUpdate = new JButton("Update");
		btnUpdate.addActionListener(new ActionListener() { 
			   public void actionPerformed(ActionEvent e) { 
			    String bname,edition,price,bid; 
			    bname = txtName.getText(); 
			    edition = txtEdition.getText(); 
			    price = txtPrice.getText(); 
			    bid  = txtBookID.getText(); 
			    try { 
			pst = con.prepareStatement("update book set Name=?,Edition=?,Price=? where ID =?"); 
			       pst.setString(1, bname); 
			                pst.setString(2, edition); 
			                pst.setString(3, price); 
			                pst.setString(4, bid); 
			                pst.executeUpdate(); 
			JOptionPane.showMessageDialog(null, "Updating Record "+txtBookID.getText()+"!"); 
			                table_load(); 
			               
			                txtName.setText(""); 
			                txtEdition.setText(""); 
			                txtPrice.setText(""); 
			                txtBookID.setText(""); 
			                txtBookID.requestFocus(); 
			    } 
			      
			    catch (SQLException e1) { 
			    e1.printStackTrace(); 
			    } 
			   } 
			  }); 
		
		btnUpdate.setBounds(77, 151, 65, 21);
		frame.getContentPane().add(btnUpdate);
		
		
		
		
		JButton btnDelete = new JButton("Delete");
		btnDelete.addActionListener(new ActionListener() { 
			   public void actionPerformed(ActionEvent e) { 
				   	String bid; 
				   	bid = txtBookID.getText(); 
			      try { 
			    	  pst = con.prepareStatement("delete from book where ID =?"); 
			    
			              pst.setString(1, bid); 
			              pst.executeUpdate();  
			              JOptionPane.showMessageDialog(null, "Deleting Record "+txtBookID.getText()+"!"); 
			              table_load(); 
			              txtName.setText(""); 
			              txtEdition.setText(""); 
			              txtPrice.setText(""); 
			              txtBookID.setText(""); 
			              txtName.requestFocus(); 
			     }catch (SQLException e1) { 
			     e1.printStackTrace(); 
			    } 
			   } 
			  }); 
		btnDelete.setBounds(152, 151, 61, 21);
		frame.getContentPane().add(btnDelete);
		 

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		JPanel panel_1 = new JPanel();
		panel_1.setBounds(10, 182, 203, 71);
		panel_1.setBorder(new TitledBorder(null, "Insert Search", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		frame.getContentPane().add(panel_1);
		panel_1.setLayout(null);
		
		JLabel lblNewLabel_1_3 = new JLabel("Book Id");
		lblNewLabel_1_3.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNewLabel_1_3.setBounds(20, 25, 61, 15);
		panel_1.add(lblNewLabel_1_3);
		
		txtBookID = new JTextField();
		txtBookID.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				
			}
		});
		txtBookID.setColumns(10);
		txtBookID.setBounds(97, 24, 96, 19);
		panel_1.add(txtBookID);
		
		JLabel lblBookTableShop = new JLabel("Book Table Shop");
		lblBookTableShop.setBounds(230, 17, 182, 29);
		lblBookTableShop.setFont(new Font("Berlin Sans FB", Font.BOLD, 23));
		frame.getContentPane().add(lblBookTableShop);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(223, 170, 203, 21);
		frame.getContentPane().add(scrollPane);
		
		
		
		
		
		// table
//		JScrollPane scrollPane_1 = new JScrollPane();
//		scrollPane_1.setBounds(405, 56, 21, 116);
//		frame.getContentPane().add(scrollPane_1);
//		  table = new JTable(); 
//		  scrollPane.setViewportView(table);
//		JTable table = new JTable();
//		JScrollPane scrollPane = new JScrollPane(table);
//		panel.add(scrollPane);
	}
}
