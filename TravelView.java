import javax.swing.*;
import java.awt.event.*;

public class TravelView extends JFrame implements ActionListener {
    private JTextField distanceTF, fuelEfficiencyTF, fuelPriceTF, parkingFeeTF, tollFeeTF;
    private JButton submitButton, showHistoryButton, deleteLogButton;
    private JLabel resultLabel; 

    public TravelView() {
        setTitle("Travel Cost Calculator");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel distanceLabel = new JLabel("Distance (miles):");
        distanceLabel.setBounds(50, 50, 150, 30);
        add(distanceLabel);

        distanceTF = new JTextField();
        distanceTF.setBounds(200, 50, 150, 30);
        add(distanceTF);

        JLabel fuelEfficiencyLabel = new JLabel("Fuel Efficiency (mpg):");
        fuelEfficiencyLabel.setBounds(50, 100, 150, 30);
        add(fuelEfficiencyLabel);

        fuelEfficiencyTF = new JTextField();
        fuelEfficiencyTF.setBounds(200, 100, 150, 30);
        add(fuelEfficiencyTF);

        JLabel fuelPriceLabel = new JLabel("Fuel Price ($ per gallon):");
        fuelPriceLabel.setBounds(50, 150, 150, 30);
        add(fuelPriceLabel);

        fuelPriceTF = new JTextField();
        fuelPriceTF.setBounds(200, 150, 150, 30);
        add(fuelPriceTF);

        JLabel parkingFeeLabel = new JLabel("Parking Fee ($):");
        parkingFeeLabel.setBounds(50, 200, 150, 30);
        add(parkingFeeLabel);

        parkingFeeTF = new JTextField();
        parkingFeeTF.setBounds(200, 200, 150, 30);
        add(parkingFeeTF);

        JLabel tollFeeLabel = new JLabel("Toll Fee ($):");
        tollFeeLabel.setBounds(50, 250, 150, 30);
        add(tollFeeLabel);

        tollFeeTF = new JTextField();
        tollFeeTF.setBounds(200, 250, 150, 30);
        add(tollFeeTF);

        submitButton = new JButton("Submit");
        submitButton.setBounds(50, 300, 100, 30);
        add(submitButton);

        showHistoryButton = new JButton("Show History");
        showHistoryButton.setBounds(200, 300, 150, 30);
        add(showHistoryButton);

        deleteLogButton = new JButton("Delete Log");
        deleteLogButton.setBounds(125, 350, 150, 30);
        add(deleteLogButton);

        resultLabel = new JLabel("Total Cost: $0.00"); 
        resultLabel.setBounds(50, 400, 250, 30);
        add(resultLabel);

        submitButton.addActionListener(this);

        showHistoryButton.addActionListener(_e -> new TravelHistory().setVisible(true));

        deleteLogButton.addActionListener(e -> {
            FileHandler.clearLog();
            JOptionPane.showMessageDialog(null, "Travel history cleared successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        });

        setVisible(true);
    }

    
   public void actionPerformed(ActionEvent ae) {
    try {
        double distance = Double.parseDouble(distanceTF.getText());
        double fuelEfficiency = Double.parseDouble(fuelEfficiencyTF.getText());
        double fuelPrice = Double.parseDouble(fuelPriceTF.getText());
        double parkingFee = Double.parseDouble(parkingFeeTF.getText());
        double tollFee = Double.parseDouble(tollFeeTF.getText());

        TravelCost travelCost = new TravelCost(distance, fuelEfficiency, fuelPrice, parkingFee, tollFee);
        FileHandler.saveToFile(travelCost.getFormattedData()); 

        this.setVisible(false);
        new TravelResult(travelCost.calculateTotalCost()).setVisible(true);
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, "Please enter valid numeric values!", "Input Error", JOptionPane.ERROR_MESSAGE);
    }
}

}
