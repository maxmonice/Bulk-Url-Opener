package com.bulkurlopener;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JButton;
import java.net.URI;
import java.io.IOException;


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
        JScrollPane urlScrollPane = new JScrollPane();
        JButton urlButton = new JButton("Execute");


        urlButton.addActionListener(e -> {
            String input = urlInput.getText();
            String[] urls = input.split("\\R");
            for (String url : urls) {
                if(!url.isBlank()) {
                    url = url.trim();
                    try {
                        URI uri = URI.create(url);
                        String scheme = uri.getScheme();
                        if(!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme)){
                            System.out.println("Unsupported Protocol: " + url);
                            continue;
                        }
                        String host = uri.getHost();
                        if(host == null || host.isBlank()){
                            System.out.println("Invalid Host:" + url);
                            continue;
                        }
                        try {
                            ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "start", "chrome", url);
                            pb.start();
                        } catch (IOException io) {
                            io.printStackTrace();
                        }
                    } catch (IllegalArgumentException ex) {
                        System.out.println("Invalid URL: " + url);
                    }
                    System.out.println(url);
                }
            }
        });
        
        panel.add(urlLabel);
        panel.add(urlInput);
        panel.add(urlScrollPane);
        panel.add(urlButton);
        

        frame.add(panel);
        frame.setVisible(true);
    
        });
    }
}
