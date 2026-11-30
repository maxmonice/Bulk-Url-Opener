package com.bulkurlopener;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JLabel;


public class App 
{
    public static void main( String[] args )
    {
        SwingUtilities.invokeLater(() -> {
    
        JFrame frame = new JFrame("Bulk URL Opener");
        frame.setSize(800,600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        JTextArea urlInput = new JTextArea(15,50);
        JLabel urlLabel = new JLabel("Enter URL(s)");

        panel.add(urlLabel);
        panel.add(urlInput);

        frame.add(panel);
        frame.setVisible(true);
    
        });
    }
}
