
// import java.awt.Choice;
// import java.awt.Color;
// import java.awt.Font;
// import java.awt.Image;
// import java.awt.event.ActionListener;
// import javax.swing.ImageIcon;
// import javax.swing.JButton;
// import javax.swing.JFrame;
// import javax.swing.JLabel;
// import javax.swing.JOptionPane;
// import javax.swing.JPanel;
// import javax.swing.JTextField;
// import javax.swing.border.LineBorder;
// import javax.swing.border.TitledBorder;

// public  class Signup extends  JFrame  implements ActionListener

// {
//     JButton  back, create;
//     Choice accountType;
//     JTextField meter, username, name, password;
//                Signup()
//                  {
//            setTitle("Signup Form");
//            setSize(700, 400);
//            setLocation(450,150);
//               setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//               getContentPane().setBackground(Color.white);

//         JPanel panel = new JPanel();
//         panel.setBounds(30, 30, 650, 300);
//         panel.setBorder(new TitledBorder(new LineBorder(new Color(173, 216, 230), 2), "Create-Account", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(172, 216, 230)));
//         panel.setBackground(Color.WHITE);
//         panel.setLayout(null);
//         panel.setForeground(new Color(34, 139, 34));
//         add(panel);

//         JLabel heading = new JLabel("Create Account");
//         heading.setBounds(100, 50, 140, 20);
//         // heading.setFont(heading.getFont().deriveFont(20f));
//         heading.setForeground(new Color(34, 139, 34));
//          heading.setFont(new Font("Tahoma", Font.BOLD, 14));
//         panel.add(heading);

//              accountType = new Choice();
//         accountType.add("Admin");
//         accountType.add("Customer");
//         accountType.setBounds(260, 50, 150, 20);
//         panel.add(accountType);

//            JLabel lblmeter = new JLabel("Meter Number");
//         lblmeter.setBounds(100, 90, 140, 20);
//          lblmeter.setForeground(new Color(34, 139, 34));
//         lblmeter.setFont(new Font("Tahoma", Font.BOLD, 14));
//             panel.add(lblmeter);

//                meter = new JTextField();
//         meter.setBounds(260, 90, 150, 20);
//         meter.setVisible(true);
//         panel.add(meter);

//         JLabel lblusername = new JLabel("Username");
//         lblusername.setBounds(100, 130, 140, 20);
//         lblusername.setForeground(new Color(34, 139, 34));
//         lblusername.setFont(new Font("Tahoma", Font.BOLD, 14));
//         panel.add(lblusername);

//         username = new JTextField();
//         username.setBounds(260, 130, 150, 20);
//         panel.add(username);

//         JLabel lblname = new JLabel("Name");
//         lblname.setBounds(100, 170, 140, 20);
//         lblname.setForeground(new Color(34, 139, 34));
//         lblname.setFont(new Font("Tahoma", Font.BOLD, 14));
//         panel.add(lblname);

//                name = new JTextField();
//         name.setBounds(260, 170, 150, 20);
//         panel.add(name);

//          JLabel lblpassword = new JLabel("Password");
//         lblpassword.setBounds(100, 210, 140, 20);
//         lblpassword.setForeground(new Color(34, 139, 34));
//         lblpassword.setFont(new Font("Tahoma", Font.BOLD, 14));
//         panel.add(lblpassword);

//           password = new JTextField();
//         password.setBounds(260, 210, 150, 20);
//         panel.add(password);

//         create = new JButton("Create");
//         create.setBounds(100, 250, 100, 30);
//         create.setBackground(Color.BLACK);
//         create.setForeground(Color.WHITE);
//         create.addActionListener(this);
//         panel.add(create);

//          back = new JButton("Back");
//         back.setBounds(300, 250, 100, 30);
//         back.setBackground(Color.BLACK);
//         back.setForeground(Color.WHITE);
//         back.addActionListener(this);
//         panel.add(back);

//             ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/signupImage.png"));
//         Image i2 = i1.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
//         ImageIcon i3 = new ImageIcon(i2);
//         JLabel image = new JLabel(i3);
//         image.setBounds(415, 30, 250, 250);
//         panel.add(image);

//                 setLayout(null);
//               setLocationRelativeTo(null);
//                 setVisible(true);
//                }
//                public void actionPerformed(java.awt.event.ActionEvent e) 
//                {
//                    if (e.getSource() == create) {
//                        // Handle create button action
//                           String atype  = accountType.getSelectedItem();

//                             String susername  = username.getText();

//                             String sname  = name.getText();
//                             String spassword  = password.getText();
//                             String smeter  = meter.getText();

//                             try {
//                                 Conn c = new Conn();
//                                  String query = "insert into login values('" + atype + "','" + susername + "','" + sname + "','" + spassword + "','" + smeter + "')";
//                                 c.s.executeUpdate(query);
//                                 JOptionPane.showMessageDialog(null, "Account Created Successfully");
//                                 setVisible(false);
//                                 new Login();
//                             } catch (Exception ex) {
//                                 ex.printStackTrace();
//                             }

//                     //    System.out.println("Create button clicked");
//                    } else if (e.getSource() == back) {
//                        // Handle back button action
//                        //System.out.println("Back button clicked");
//                        new Login();
//                        setVisible(false);
//                    }
//                }

//     public static void main(String[] args) 
//     {
//        new Signup();
//     }

// }

import java.awt.Choice;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;
import java.sql.ResultSet;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;

public class Signup extends JFrame implements ActionListener {
    JButton back, create;
    Choice accountType;
    JTextField meter, username, name, password;

    Signup() {
        setTitle("Signup Form");
        setSize(700, 400);
        setLocation(450, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.white);

        JPanel panel = new JPanel();
        panel.setBounds(30, 30, 650, 300);
        panel.setBorder(new TitledBorder(new LineBorder(new Color(173, 216, 230), 2), "Create-Account",
                TitledBorder.LEADING, TitledBorder.TOP, null, new Color(172, 216, 230)));
        panel.setBackground(Color.WHITE);
        panel.setLayout(null);
        panel.setForeground(new Color(34, 139, 34));
        add(panel);

        JLabel heading = new JLabel("Create Account");
        heading.setBounds(100, 50, 140, 20);
        heading.setForeground(new Color(34, 139, 34));
        heading.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(heading);

        accountType = new Choice();
        accountType.add("Admin");
        accountType.add("Customer");
        accountType.setBounds(260, 50, 150, 20);
        panel.add(accountType);

        JLabel lblmeter = new JLabel("Meter Number");
        lblmeter.setBounds(100, 90, 140, 20);
        lblmeter.setForeground(new Color(34, 139, 34));
        lblmeter.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblmeter.setVisible(false);
        panel.add(lblmeter);

        meter = new JTextField();
        meter.setBounds(260, 90, 150, 20);
        meter.setVisible(false);
        panel.add(meter);

        JLabel lblusername = new JLabel("Username");
        lblusername.setBounds(100, 130, 140, 20);
        lblusername.setForeground(new Color(34, 139, 34));
        lblusername.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(lblusername);

        username = new JTextField();
        username.setBounds(260, 130, 150, 20);
        panel.add(username);

        JLabel lblname = new JLabel("Name");
        lblname.setBounds(100, 170, 140, 20);
        lblname.setForeground(new Color(34, 139, 34));
        lblname.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(lblname);

        name = new JTextField();
        name.setBounds(260, 170, 150, 20);
        panel.add(name);

        meter.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent fe) {
            }

            @Override
            public void focusLost(FocusEvent fe) {
                try {
                    Conn c = new Conn();
                    ResultSet rs = c.s.executeQuery("select * from login where meter_no = '" + meter.getText() + "'");
                    while (rs.next()) {
                        name.setText(rs.getString("name"));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        JLabel lblpassword = new JLabel("Password");
        lblpassword.setBounds(100, 210, 140, 20);
        lblpassword.setForeground(new Color(34, 139, 34));
        lblpassword.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(lblpassword);

        password = new JTextField();
        password.setBounds(260, 210, 150, 20);
        panel.add(password);

        accountType.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent ae) {
                String user = accountType.getSelectedItem();
                if (user.equals("Customer")) {
                    lblmeter.setVisible(true);
                    meter.setVisible(true);
                    name.setEditable(false);
                } else {
                    lblmeter.setVisible(false);
                    meter.setVisible(false);
                    name.setEditable(true);
                }
            }
        });

        create = new JButton("Create");
        create.setBounds(100, 250, 100, 30);
        create.setBackground(Color.BLACK);
        create.setForeground(Color.WHITE);
        create.addActionListener(this);
        panel.add(create);

        back = new JButton("Back");
        back.setBounds(300, 250, 100, 30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        panel.add(back);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/signupImage.png"));
        Image i2 = i1.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(415, 30, 250, 250);
        panel.add(image);

        setLayout(null);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == create) {
            String atype = accountType.getSelectedItem();
            String susername = username.getText();
            String sname = name.getText();
            String spassword = password.getText();
            String smeter = meter.getText();

            try {
                Conn c = new Conn();
                String query = null;
                if (atype.equals("Admin")) {
                    query = "insert into login values('" + smeter + "', '" + susername + "', '" + sname + "', '"
                            + spassword + "', '" + atype + "')";
                } else {
                    query = "update login set username = '" + susername + "', password = '" + spassword + "', user = '"
                            + atype + "' where meter_no = '" + smeter + "'";
                }
                // String query = "insert into login values('" + atype + "','" + susername +
                // "','" + sname + "','" + spassword + "','" + smeter + "')";
                c.s.executeUpdate(query);

                JOptionPane.showMessageDialog(null, "Account Created Successfully");
                setVisible(false);
                new Login();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource() == back) {

            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Signup();
    }
}
