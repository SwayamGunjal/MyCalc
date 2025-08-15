import java.awt.*;  
import java.awt.event.*;  

class MyCalc extends WindowAdapter implements ActionListener { 
    Frame frame; 
    Label displayLabel;
    Button[] numberButtons = new Button[10];
    Button addButton, subtractButton, multiplyButton, divideButton, modulusButton;
    Button calculateButton, clearButton, decimalButton, negateButton, backButton;
    double firstNumber, secondNumber, result;
    int operation; // 1: add, 2: subtract, 3: multiply, 4: divide, 5: modulus

    MyCalc() {  
        frame = new Frame("Simple Calculator");
        
        // Initialize display label
        displayLabel = new Label(); 
        displayLabel.setBackground(Color.LIGHT_GRAY);
        displayLabel.setBounds(50, 50, 260, 60);
        
        // Create number buttons
        for (int i = 0; i < 10; i++) {
            numberButtons[i] = new Button(String.valueOf(i));
            numberButtons[i].setBounds(50 + (i % 3) * 70, 200 + (i / 3) * 70, 50, 50);
            numberButtons[i].addActionListener(this);
        }

        // Create operation buttons
        addButton = createButton("+", 260, 200);
        subtractButton = createButton("-", 260, 270);
        multiplyButton = createButton("*", 260, 340);
        divideButton = createButton("/", 260, 130);
        modulusButton = createButton("%", 190, 130);
        calculateButton = createButton("=", 245, 410);
        clearButton = createButton("CE", 50, 130);
        decimalButton = createButton(".", 190, 410);
        negateButton = createButton("+/-", 50, 410);
        backButton = createButton("back", 120, 130);

        // Add components to frame
        frame.add(displayLabel);  
        for (Button button : numberButtons) {
            frame.add(button);
        }
        frame.add(addButton);
        frame.add(subtractButton);
        frame.add(multiplyButton);
        frame.add(divideButton);
        frame.add(modulusButton);
        frame.add(calculateButton);
        frame.add(clearButton);
        frame.add(decimalButton);
        frame.add(negateButton);
        frame.add(backButton);

        frame.addWindowListener(this);
        frame.setSize(360, 500);  
        frame.setLayout(null);  
        frame.setVisible(true);  
    } 

    private Button createButton(String label, int x, int y) {
        Button button = new Button(label);
        button.setBounds(x, y, 50, 50);
        button.addActionListener(this);
        return button;
    }

    // Close the window
    public void windowClosing(WindowEvent e) {
        frame.dispose();
    }

    public void actionPerformed(ActionEvent e) { 
        String currentText = displayLabel.getText();
        
        // Handle number button clicks
        for (int i = 0; i < numberButtons.length; i++) {
            if (e.getSource() == numberButtons[i]) {
                displayLabel.setText(currentText + i);
                return;
            }
        }

        // Handle decimal point
        if (e.getSource() == decimalButton) {
            displayLabel.setText(currentText + ".");
            return;
        }

        // Handle negate
        if (e.getSource() == negateButton) {
            displayLabel.setText("-" + currentText);
            return;
        }

        // Handle backspace
        if (e.getSource() == backButton) {
            if (currentText.length() > 0) {
                displayLabel.setText(currentText.substring(0, currentText.length() - 1));
            }
            return;
        }

        // Handle arithmetic operations
        try {
            if (e.getSource() == addButton) {
                firstNumber = Double.parseDouble(currentText);
                operation = 1;
            } else if (e.getSource() == subtractButton) {
                firstNumber = Double.parseDouble(currentText);
                operation = 2;
            } else if (e.getSource() == multiplyButton) {
                firstNumber = Double.parseDouble(currentText);
                operation = 3;
            } else if (e.getSource() == divideButton) {
                firstNumber = Double.parseDouble(currentText);
                operation = 4;
            } else if (e.getSource() == modulusButton) {
                firstNumber = Double.parseDouble(currentText);
                operation = 5;
            } else if (e.getSource() == calculateButton) {
                secondNumber = Double.parseDouble(currentText);
                switch (operation) {
                    case 1: result = firstNumber + secondNumber; break;
                    case 2: result = firstNumber - secondNumber; break;
                    case 3: result = firstNumber * secondNumber; break;
                    case 4: result = firstNumber / secondNumber; break;
                    case 5: result = firstNumber % secondNumber; break;
                }
                displayLabel.setText(String.valueOf(result));
                return;
            }
            displayLabel.setText(""); // Clear display for next input
        } catch (NumberFormatException ex) {
            displayLabel.setText("Invalid Input");
        }
        
        // Handle clear
        if (e.getSource() == clearButton) {
            firstNumber = 0;
            secondNumber = 0;
            operation = 0;
            displayLabel.setText("");
        }
    }  

    // Main method to run the calculator
    public static void main(String[] args) {  
        new SimpleCalculator();  
    }
}
