import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Lab06_6 {

    public static void main(String[] args) {
        JFrame frame = new JFrame("แกลเลอรีรูปภาพ");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

        // รายชื่อไฟล์รูป 5 รูป
        String[] images = {
                "D:/im11.jpg",
                "D:/im22.jpg",
                "D:/im3.jpg",
                "D:/im4.jpg",
                "D:/im5.jpg",
        };

        for (String path : images) {
            // โหลดและย่อรูป
            ImageIcon icon = new ImageIcon(path);
            Image img = icon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
            JLabel label = new JLabel(new ImageIcon(img));

            // เมื่อคลิกรูป
            label.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    showLargeImage(path);
                }
            });

            panel.add(label);
        }

        frame.add(new JScrollPane(panel));
        frame.setLocationRelativeTo(null); //เเสดงหน้าต่างหลักกลางจอ
        frame.setVisible(true);
    }

    // แสดงรูปขนาดใหญ่
    private static void showLargeImage(String path) {
        JFrame imgFrame = new JFrame("รูปขนาดใหญ่ 800x800");
        imgFrame.setSize(850, 850); //พื้นที่ขอบหน้าต่าง

        ImageIcon icon = new ImageIcon(path);

        // โหลดรูปเเละปรับขนาดให้พอดีกับ 800x800
        Image scaledImg = icon.getImage().getScaledInstance(800,800, Image.SCALE_SMOOTH);
        JLabel imgLabel = new JLabel(new ImageIcon(scaledImg));

        imgFrame.add(new JScrollPane(imgLabel));
        imgFrame.setLocationRelativeTo(null); // เเสดงรูปใหญ่กลางจอ
        imgFrame.setVisible(true);
    }
}

