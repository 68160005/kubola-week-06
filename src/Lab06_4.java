import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Lab06_4 {

    public static void main(String[] args) {

        // สร้างหน้าต่าง
        JFrame f = new JFrame("Button with Image");
        f.setSize(300, 250);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);

        // โหลดรูปภาพ
        ImageIcon pic1 = new ImageIcon("D:/AAAMpyz.jpg");

        // ปรับขนาดรูปภาพ
        Image img = pic1.getImage();
        Image scaledImg = img.getScaledInstance(120, 120, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImg);

        // สร้างปุ่มพร้อมรูปภาพ
        JButton b1 = new JButton(scaledIcon);
        b1.setPreferredSize(new Dimension(150,150));

        // เหตุการณ์เมื่อคลิกปุ่ม
        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                JFrame imageFrame = new JFrame("Full Size Image");
                imageFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

                JLabel labelFull = new JLabel(pic1);
                imageFrame.add(labelFull);

                imageFrame.pack();
                imageFrame.setVisible(true);
            }
        });

        // จัด layout และเพิ่มปุ่ม
        f.setLayout(new FlowLayout());
        f.add(b1);

        // แสดงหน้าต่าง
        f.setVisible(true);
    }
}