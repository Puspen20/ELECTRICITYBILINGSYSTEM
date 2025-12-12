import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.management.MBeanParameterInfo;
import javax.swing.ImageIcon;

public class NewCustomer extends JFrame  implements  ActionListener{
    JTextField tfname, tfaddress, tfcity, tfstate, tfemail, tfphonenumber;
              JButton next, cancel;
              JLabel Iblmeter;
            NewCustomer()
             {
                // PANEL
                setSize(700, 500);
                setLocation(400, 200);
                JPanel p = new JPanel();
                p.setLayout(null);
                p.setBackground(Color.yellow);
                add(p);

                // headings
                JLabel heading = new JLabel("NEW CUSTOMER FORM");
                heading.setBounds(200, 10, 300, 40);
                heading.setFont(new Font("serif", Font.BOLD, 25));
                heading.setForeground(Color.black);
                p.add(heading);

                      //  customer name
                JLabel Iblname = new JLabel(" CUSTOMER NAME");
                 Iblname.setBounds(100, 60, 300, 30);
                Iblname.setFont(new Font("serif", Font.BOLD, 15));
                Iblname.setForeground(Color.black);
                p.add(Iblname);


                // 
                tfname= new JTextField();
                tfname.setBounds(280, 65, 250, 20);
                p.add(tfname);

                //  METER NUMBER
                JLabel Iblmeterno = new JLabel("METER NUMBER");
                Iblmeterno.setBounds(100, 100, 300, 30);
                Iblmeterno.setFont(new Font("serif", Font.BOLD, 15));
                Iblmeterno.setForeground(Color.black);
                p.add(Iblmeterno);

                // 
                 Iblmeter = new JLabel("");
                Iblmeter.setBounds(280, 105, 250, 20);
                p.add(Iblmeter);

                Random ran = new Random();
                long number= ran.nextLong()%1000000;
                Iblmeter.setText(""+Math.abs(number));


                // ADDRES
                JLabel Ibladdress = new JLabel("ADDRESS");
                Ibladdress.setBounds(100, 140, 300, 30);
                Ibladdress.setFont(new Font("serif", Font.BOLD, 15));
                Ibladdress.setForeground(Color.black);
                p.add(Ibladdress);


                tfaddress= new JTextField();
                tfaddress.setBounds(280, 145, 250, 20);
                p.add(tfaddress);

                // CITY
                JLabel Iblcity = new JLabel("CITY");
                Iblcity.setBounds(100, 180, 300, 30);
                Iblcity.setFont(new Font("serif", Font.BOLD, 15));
                Iblcity.setForeground(Color.black);
                p.add(Iblcity);

                 tfcity= new JTextField();
                tfcity.setBounds(280, 185, 250, 20);    
                p.add(tfcity);

                //state
                JLabel Iblstate = new JLabel("STATE");
                Iblstate.setBounds(100, 220, 300, 30);

                Iblstate.setFont(new Font("serif", Font.BOLD, 15));
                Iblstate.setForeground(Color.black);
                p.add(Iblstate);
                 tfstate= new JTextField();
                tfstate.setBounds(280, 225, 250, 20);
                p.add(tfstate);




                // email
                JLabel Iblemail = new JLabel("EMAIL ID");
                Iblemail.setBounds(100, 260, 300, 30);
                Iblemail.setFont(new Font("serif", Font.BOLD, 15));
                Iblemail.setForeground(Color.black);
                p.add(Iblemail);

                 tfemail= new JTextField();
                tfemail.setBounds(280, 265, 250, 20);
                p.add(tfemail);

                // phone number
                JLabel Iblphonenumber = new JLabel("PHONE NUMBER");
                Iblphonenumber.setBounds(100, 300, 300, 30);
                Iblphonenumber.setFont(new Font("serif", Font.BOLD, 15));
                Iblphonenumber.setForeground(Color.black);

                p.add(Iblphonenumber);

                 tfphonenumber= new JTextField();
                tfphonenumber.setBounds(280, 305, 250, 20);

                p.add(tfphonenumber);

               next= new JButton("Next");
                next.setBounds(400, 350, 100, 30);
                next.setBackground(Color.black);
                next.setForeground(Color.white);
                 next.addActionListener(this);
                p.add(next);


                // cancel button
                cancel= new JButton("Cancel");
                cancel.setBounds(250, 350, 100, 30);
                cancel.setBackground(Color.black);
                cancel.setForeground(Color.white);
                 cancel.addActionListener(this);
                p.add(cancel);
                    setLayout (new BorderLayout());
                    add(p,"Center");
                    

                // image
                  ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/hicon1.jpg"));
        Image i2 = i1.getImage().getScaledInstance(150, 300, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        add(image, "West");
        
        getContentPane().setBackground(Color.WHITE);
        


           setVisible(true);
        }

    public void actionPerformed(ActionEvent ae)
    {
        String action = ae.getActionCommand();

        if (ae.getSource() == next) {

            String name = tfname.getText();
            String meter = Iblmeter.getText();
            String address = tfaddress.getText();
            String city = tfcity.getText();
            String state = tfstate.getText();
            String email = tfemail.getText();
            String phone = tfphonenumber.getText();

             String query1 = "insert into customer values('"+name+"', '"+meter+"', '"+address+"', '"+city+"', '"+state+"', '"+email+"', '"+phone+"')";
            String query2 = "insert into login values('"+meter+"', '', '"+name+"', '', '')";
            
               try {
                Conn c = new Conn();
                c.s.executeUpdate(query1);
                c.s.executeUpdate(query2);

                JOptionPane.showMessageDialog(null, "Customer Details Inserted Successfully");
                setVisible(false);
                new MeterInfo(meter);
                   
                } 
            catch (Exception e) {
                e.printStackTrace();
            }


            // Add code to handle the next action, such as saving the data or moving to the next form
        } else if (ae.getSource() == cancel) {
            setVisible(false);
        }
    }

    public static void main(String[] args) 
    {
        new NewCustomer();
    }

    
}