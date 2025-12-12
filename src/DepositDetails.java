
import java.awt.Choice;
import java.awt.Color;
import java.awt.Desktop;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
// import javax.naming.directory.SearchControls;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JTable;
//  import org.apache.commons.dbutils.DbUtils;

import net.proteanit.sql.DbUtils;

public class DepositDetails extends JFrame implements ActionListener {
  Choice meternumber;
  Choice cmonth;
  JTable table;
  JButton search, print;

  DepositDetails() {

    setTitle("Deposit Details");
    setSize(700, 700);
    setLocation(400, 100);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);
    setLayout(null);
    getContentPane().setBackground(Color.white);

    JLabel Iblmeternumber = new JLabel(" Search by Meter Number");
    Iblmeternumber.setBounds(20, 20, 150, 20);
    add(Iblmeternumber);

    //
    meternumber = new Choice();
    meternumber.setBounds(180, 20, 150, 20);
    add(meternumber);

    try {
      Conn c = new Conn();
      ResultSet rs = c.s.executeQuery("SELECT meter_no FROM customer");
      while (rs.next()) {
        meternumber.add(rs.getString("meter_no"));

      }
    } catch (Exception e) {
      e.printStackTrace();
    }

    JLabel Iblmonth = new JLabel(" Search by Month");
    Iblmonth.setBounds(400, 20, 100, 20);
    add(Iblmonth);

    //
    cmonth = new Choice();
    cmonth.setBounds(520, 20, 150, 20);
    cmonth.add("January");
    cmonth.add("February");
    cmonth.add("March");
    cmonth.add("April");
    cmonth.add("May");
    cmonth.add("June");
    cmonth.add("July");
    cmonth.add("August");
    cmonth.add("September");
    cmonth.add("October");
    cmonth.add("November");
    cmonth.add("December");
    add(cmonth);
    // table
    table = new JTable();

    try {
      Conn c = new Conn();
      // String query = "SELECT * FROM bill WHERE meter_no =
      // '"+meternumber.getSelectedItem()+"' AND month =
      // '"+cmonth.getSelectedItem()+"'";
      ResultSet rs = c.s.executeQuery("select * from bill");
      table.setModel(net.proteanit.sql.DbUtils.resultSetToTableModel(rs));
      // table.setBounds(0, 100, 700, 500);
      add(table);
    } catch (Exception e) {
      e.printStackTrace();
    }

    JScrollPane sp = new JScrollPane(table);
    sp.setBounds(0, 100, 700, 600);
    add(sp);

    search = new JButton("Search");
    search.setBounds(20, 70, 80, 20);
    search.addActionListener(this);
    add(search);

    print = new JButton("print");
    print.setBounds(120, 70, 80, 20);
    print.addActionListener(this);
    add(print);

    setVisible(true);
  }

  public void actionPerformed(ActionEvent ae) {
    if (ae.getSource() == search) {
      String query = "select * from bill where meter_no = '" + meternumber.getSelectedItem() + "' and month = '"
          + cmonth.getSelectedItem() + "'";

      // String query ="select * from bill where meter_no "

      try {
        Conn c = new Conn();
        ResultSet rs = c.s.executeQuery(query);
        table.setModel(net.proteanit.sql.DbUtils.resultSetToTableModel(rs));
      } catch (Exception e) {

      }
    }

    else {
      try {
        table.print();
      } catch (Exception e) {
        e.printStackTrace();
      }
    }
  }

  public static void main(String[] args) {
    new DepositDetails();

  }
}
