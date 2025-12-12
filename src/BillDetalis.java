
import java.sql.ResultSet;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;

import net.proteanit.sql.DbUtils;



public class BillDetalis extends  JFrame
{

     BillDetalis( String meter)
    {
        setSize(700,650);
        setLocation(400,150);
        setTitle("Electricity Bill Details");
        getContentPane().setBackground(java.awt.Color.WHITE);
        setLayout(null);
           JTable table = new JTable();
           try {
               Conn c = new Conn();
            String query = "select * from bill where meter_no = '"+meter+"'";
            
            ResultSet rs = c.s.executeQuery(query);
            
            table.setModel(DbUtils.resultSetToTableModel(rs));
           } 
           catch (Exception e) 
           {
            e.printStackTrace();
           }

       JScrollPane sp = new JScrollPane(table);
        sp.setBounds(0, 0, 700, 650);
        add(sp);


        setVisible(true);
    }

    public static void main(String[] args) 
    {
        new BillDetalis("");
    }
}


// import java.awt.*;
// import java.sql.*;
// import javax.swing.*;
// public class BillDetails extends JFrame{

//     BillDetails(String meter) {
        
//         setSize(700, 650);
//         setLocation(400, 150);
        
//         getContentPane().setBackground(Color.WHITE);

//         String[] columnNames = {"Meter No", "Month", "Units", "Amount", "Status"};
//         Object[][] data = {};

//         JTable table = new JTable(data, columnNames);

//         try {
//             Conn c = new Conn();
//             String query = "select * from bill where meter_no = '"+meter+"'";
//             ResultSet rs = c.s.executeQuery(query);

//             java.util.List<Object[]> rowList = new java.util.ArrayList<>();
//             while (rs.next()) {
//                 Object[] row = new Object[5];
//                 row[0] = rs.getString("meter_no");
//                 row[1] = rs.getString("month");
//                 row[2] = rs.getString("units");
//                 row[3] = rs.getString("amount");
//                 row[4] = rs.getString("status");
//                 rowList.add(row);
//             }
//             Object[][] rows = new Object[rowList.size()][5];
//             for (int i = 0; i < rowList.size(); i++) {
//                 rows[i] = rowList.get(i);
//             }
//             table.setModel(new javax.swing.table.DefaultTableModel(rows, columnNames));
//         } catch (SQLException sqlEx) {
//             JOptionPane.showMessageDialog(this, "Database error: " + sqlEx.getMessage());
//         } catch (NullPointerException nullEx) {
//             JOptionPane.showMessageDialog(this, "Connection error: " + nullEx.getMessage());
//         }

//         JScrollPane sp = new JScrollPane(table);
//         sp.setBounds(0, 0, 700, 650);
//         add(sp);

//         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         setVisible(true);
//     }

//     public static void main(String[] args) {
//         SwingUtilities.invokeLater(() -> new BillDetails(""));
//     }
// }