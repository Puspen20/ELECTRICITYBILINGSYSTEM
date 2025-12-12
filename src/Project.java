
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.KeyStroke;

public class Project extends JFrame implements ActionListener {
  String atype, meter;

  Project(String atype, String meter) {
    this.atype = atype;
    this.meter = meter;
    setExtendedState(JFrame.MAXIMIZED_BOTH);

    ImageIcon i1 = new ImageIcon("makima/src/icon/elect1.jpg");
    Image i2 = i1.getImage().getScaledInstance(1550, 850, Image.SCALE_DEFAULT);
    ImageIcon i3 = new ImageIcon(i2);
    JLabel image = new JLabel(i3);
    add(image);

    // munu bar
    JMenuBar mb = new JMenuBar();
    setJMenuBar(mb);
    JMenu master = new JMenu("Master");
    master.setForeground(Color.BLUE);

    // manu bar items
    JMenuItem newcustomer = new JMenuItem("New Customer");
    newcustomer.setFont(new Font("monospaced", Font.PLAIN, 12));
    newcustomer.setBackground(Color.WHITE);
    ImageIcon icon1 = new ImageIcon(ClassLoader.getSystemResource("icon/icon1.png"));
    Image image1 = icon1.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
    newcustomer.setIcon(new ImageIcon(image1));
    newcustomer.setMnemonic('D');
    newcustomer.addActionListener(this);
    newcustomer.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_D, ActionEvent.CTRL_MASK));
    master.add(newcustomer);

    // customer details
    JMenuItem customerdetails = new JMenuItem("Customer Details");
    customerdetails.setFont(new Font("monospaced", Font.PLAIN, 12));
    customerdetails.setBackground(Color.WHITE);
    ImageIcon icon2 = new ImageIcon(ClassLoader.getSystemResource("icon/icon2.png"));
    Image image2 = icon2.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
    customerdetails.setIcon(new ImageIcon(image2));
    customerdetails.setMnemonic('M');
    customerdetails.addActionListener(this);
    customerdetails.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_M, ActionEvent.CTRL_MASK));
    master.add(customerdetails);

    // Deposit Details

    JMenuItem DepositDetails = new JMenuItem("Deposit Details");
    DepositDetails.setFont(new Font("monospaced", Font.PLAIN, 12));
    DepositDetails.setBackground(Color.WHITE);
    ImageIcon icon3 = new ImageIcon(ClassLoader.getSystemResource("icon/icon3.png"));
    Image image3 = icon3.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
    DepositDetails.setIcon(new ImageIcon(image3));
    DepositDetails.setMnemonic('D');
    DepositDetails.addActionListener(this);
    DepositDetails.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_D, ActionEvent.CTRL_MASK));
    master.add(DepositDetails);

    // calculator bil1

    JMenuItem calculatorbil1 = new JMenuItem("Calculate Bill");
    calculatorbil1.setFont(new Font("monospaced", Font.PLAIN, 12));
    calculatorbil1.setBackground(Color.WHITE);
    ImageIcon icon4 = new ImageIcon(ClassLoader.getSystemResource("icon/icon5.png"));
    Image image4 = icon4.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
    calculatorbil1.setIcon(new ImageIcon(image4));
    calculatorbil1.setMnemonic('B');
    calculatorbil1.addActionListener(this);
    calculatorbil1.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_B, ActionEvent.CTRL_MASK));
    master.add(calculatorbil1);

    // 2nd menu bar

    JMenu info = new JMenu("information");
    info.setForeground(Color.RED);

    // Update Information
    JMenuItem updateinformation = new JMenuItem("Update Information");
    updateinformation.setFont(new Font("monospaced", Font.PLAIN, 12));
    updateinformation.setBackground(Color.WHITE);
    ImageIcon icon5 = new ImageIcon(ClassLoader.getSystemResource("icon/icon4.png"));
    Image image5 = icon5.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
    updateinformation.setIcon(new ImageIcon(image5));
    updateinformation.setMnemonic('P');
    updateinformation.addActionListener(this);
    updateinformation.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_P, ActionEvent.CTRL_MASK));
    info.add(updateinformation);

    // View Information

    JMenuItem viewinformation = new JMenuItem("View Information");
    viewinformation.setFont(new Font("monospaced", Font.PLAIN, 12));
    viewinformation.setBackground(Color.WHITE);
    ImageIcon icon6 = new ImageIcon(ClassLoader.getSystemResource("icon/icon6.png"));
    Image image6 = icon6.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
    viewinformation.setIcon(new ImageIcon(image6));
    viewinformation.setMnemonic('L');
    viewinformation.addActionListener(this);
    viewinformation.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_L, ActionEvent.CTRL_MASK));
    info.add(viewinformation);

    // 3rd menu bar
    JMenu user = new JMenu("User");
    user.setForeground(Color.BLUE);

    // pay bill
    JMenuItem paybill = new JMenuItem("Pay Bill");
    paybill.setFont(new Font("monospaced", Font.PLAIN, 12));
    paybill.setBackground(Color.WHITE);
    ImageIcon icon7 = new ImageIcon(ClassLoader.getSystemResource("icon/icon4.png"));
    Image image7 = icon7.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
    paybill.setIcon(new ImageIcon(image7));
    paybill.setMnemonic('R');
    paybill.addActionListener(this);
    paybill.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_R, ActionEvent.CTRL_MASK));
    user.add(paybill);
    // bill details
    JMenuItem billdetails = new JMenuItem("Bill Details");
    billdetails.setFont(new Font("monospaced", Font.PLAIN, 12));
    billdetails.setBackground(Color.WHITE);
    ImageIcon icon8 = new ImageIcon(ClassLoader.getSystemResource("icon/icon6.png"));
    Image image8 = icon8.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
    billdetails.setIcon(new ImageIcon(image8));
    billdetails.setMnemonic('B');
    billdetails.addActionListener(this);
    billdetails.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_B, ActionEvent.CTRL_MASK));
    user.add(billdetails);

    // 4th menu bar Report
    JMenu report = new JMenu("Report");
    report.setForeground(Color.RED);

    JMenuItem generatebill = new JMenuItem("Generate Bill");
    generatebill.setFont(new Font("monospaced", Font.PLAIN, 12));
    generatebill.setBackground(Color.WHITE);
    ImageIcon icon9 = new ImageIcon(ClassLoader.getSystemResource("icon/icon7.png"));
    Image image9 = icon9.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
    generatebill.setIcon(new ImageIcon(image9));
    generatebill.setMnemonic('G');
    generatebill.addActionListener(this);
    generatebill.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_G, ActionEvent.CTRL_MASK));
    report.add(generatebill);

    // 5th Utility menu bar
    JMenu utility = new JMenu("Utility");
    utility.setForeground(Color.BLUE);

    JMenuItem notepad = new JMenuItem("Notepad");
    notepad.setFont(new Font("monospaced", Font.PLAIN, 12));
    notepad.setBackground(Color.WHITE);
    ImageIcon icon10 = new ImageIcon(ClassLoader.getSystemResource("icon/icon12.png"));
    Image image10 = icon10.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
    notepad.setIcon(new ImageIcon(image10));
    notepad.setMnemonic('N');
    notepad.addActionListener(this);
    // billdetails.addActionListener(this);
    notepad.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N, ActionEvent.CTRL_MASK));
    utility.add(notepad);

    JMenuItem calculator = new JMenuItem("Calculator");
    calculator.setFont(new Font("monospaced", Font.PLAIN, 12));
    calculator.setBackground(Color.WHITE);
    ImageIcon icon11 = new ImageIcon(ClassLoader.getSystemResource("icon/icon9.png"));
    Image image11 = icon11.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
    calculator.setIcon(new ImageIcon(image11));
    calculator.setMnemonic('C');
    calculator.addActionListener(this);
    // billdetails.addActionListener(this);
    calculator.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_C, ActionEvent.CTRL_MASK));
    utility.add(calculator);

    // 6th Exit menu bar
    JMenu mexit = new JMenu("Exit");
    mexit.setForeground(Color.RED);

    JMenuItem exit = new JMenuItem("Exit");
    exit.setFont(new Font("monospaced", Font.PLAIN, 12));
    exit.setBackground(Color.WHITE);
    ImageIcon icon12 = new ImageIcon(ClassLoader.getSystemResource("icon/icon11.png"));
    Image image12 = icon12.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
    exit.setIcon(new ImageIcon(image12));
    exit.setMnemonic('W');
    exit.addActionListener(this);
    exit.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_W, ActionEvent.CTRL_MASK));
    mexit.add(exit);

    // mb.add(master);
    // mb.add(info);
    // mb.add(user);
    // mb.add(report);
    // mb.add(utility);
    // mb.add(mexit);
    if (atype.equals("Admin")) {
      mb.add(master);
    } else {
      mb.add(info);
      mb.add(user);
      mb.add(report);
    }

    mb.add(utility);
    mb.add(mexit);

    setLayout(new FlowLayout());

    setVisible(true);

    setLayout(new FlowLayout());

    setVisible(true);
  }

  public void actionPerformed(ActionEvent ae) {
    String msg = ae.getActionCommand();
    if (msg.equals("New Customer")) {
      new NewCustomer();
    } else if (msg.equals("Customer Details")) {
      new CustomerDetails();
    } else if (msg.equals("Deposit Details")) {
      new DepositDetails();
    } else if (msg.equals("Calculate Bill")) {
      new CalculateBill();
    } else if (msg.equals("View Information")) {
      new ViewInformation(meter);

    } else if (msg.equals("Update Information")) {
       new UpdateInformation(meter);

    }else if (msg.equals("Bill Details")){
      new BillDetalis(meter);

    
    }else if(msg.equals("Notepad")){
      try {
        Runtime.getRuntime().exec("notepad.exe");
      } catch (Exception e) {
        e.printStackTrace();
      }
    }else if(msg.equals("Calculator")){
      try {
        Runtime.getRuntime().exec("calc.exe");
      } catch (Exception e) {
        e.printStackTrace();
      }
    }else if (msg.equals("Exit")) {
      setVisible(false);
      new Login();
      // System.exit(0);
    }else if (msg.equals("Pay Bill")) {
      new PayBill(meter);
    } else if (msg.equals("Generate Bill")) {
            new GenerateBill(meter);
        }
      
  }

  public static void main(String[] args) {
    new Project("", "");
    // new Login();
  }

}
