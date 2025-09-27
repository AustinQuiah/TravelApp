
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TravelResult extends JFrame {
    public TravelResult(double totalCost) {
        setTitle("Travel Cost Result");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);  
        setLayout(null);

        JLabel resultLabel = new JLabel("Total Cost: $" + totalCost);
        resultLabel.setBounds(50, 50, 200, 30);
        add(resultLabel);

        JButton backButton = new JButton("Back");
        backButton.setBounds(50, 100, 100, 30);
        add(backButton);

        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                new TravelView().setVisible(true);
                dispose();  
            }
        });

        setVisible(true);
    }
}
