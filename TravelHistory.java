

import javax.swing.*;

public class TravelHistory extends JFrame {
    public TravelHistory() {
        setTitle("Travel Cost History");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null); 

        String historyText = FileHandler.loadExpenses();
        JLabel historyLabel = new JLabel("<html>" + historyText.replace("\n", "<br>") + "</html>");
        historyLabel.setBounds(20, 20, 360, 240); 

        add(historyLabel);
        setVisible(true);
    }
}
