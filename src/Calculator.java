import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.LineBorder;
import java.lang.Math;

public class Calculator {
    int window_width = 360;
    int window_heigth =  540;
    
    Color customLightGray = new Color(212, 212, 210);
    Color customDarkGray = new Color(80, 80, 80);
    Color customBlack = new Color(28, 28, 28);
    Color customOrange = new Color(255, 149, 0);
    
    //buttons symbols
    String[] buttonValues = {
        "AC", "+/-", "%", "÷", 
        "7", "8", "9", "×", 
        "4", "5", "6", "-",
        "1", "2", "3", "+",
        "0", ".", "√", "="
    };
    String[] rightSymbols = {"÷", "×", "-", "+", "="};
    String[] topSymbols = {"AC", "+/-", "%"};

    JFrame frame = new JFrame("Calculator");  
    JLabel displayLabel = new JLabel();
    //display panel
    JPanel displayPanel = new JPanel();

    //buttons panel
    JPanel buttonsPanel = new JPanel();

    //variables for clear action
    String A = "0";
    String B = null;
    String operator = null;

    //variable for sqrt
    String N = null;
     

    //Constructor 
    Calculator()
    {
        frame.setVisible(true);
        frame.setSize(window_width,window_heigth);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout() );

        //customizing the label
        displayLabel.setBackground(customBlack);
        displayLabel.setForeground(Color.white);
        displayLabel.setFont(new Font("Arial",Font.PLAIN,80));
        displayLabel.setHorizontalAlignment(JLabel.RIGHT);
        displayLabel.setText("0");
        displayLabel.setOpaque(true);

        //customizing the panels
        //for the display
        displayPanel.setLayout(new BorderLayout());
        displayPanel.add(displayLabel);
        frame.add(displayPanel,BorderLayout.NORTH);
        //for the buttons
        buttonsPanel.setLayout(new GridLayout(5,4));
        buttonsPanel.setBackground(customBlack);
        frame.add(buttonsPanel);

        

        for(int i=0;i < buttonValues.length; i++)
        {
            JButton button = new JButton();
            String buttonValue = buttonValues[i];
            button.setFont(new Font("Arial",Font.PLAIN,30));
            button.setText(buttonValue);
            button.setFocusable(false);
            buttonsPanel.add(button);
            button.setBorder(new LineBorder(customBlack));

            //styling the buttons based on their category
            if (Arrays.asList(topSymbols).contains(buttonValue))
            {
                button.setBackground(customLightGray);
                button.setForeground(customBlack);
            }
            else if (Arrays.asList(rightSymbols).contains(buttonValue))
            {
                button.setBackground(customOrange);
                button.setForeground(Color.WHITE);
            }
            else 
            {
                button.setBackground(customDarkGray);
                button.setForeground(Color.WHITE);

            }

            //add and event listenner when clicking the buttons
            button.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e)
                {
                    JButton button = (JButton) e.getSource();
                    String buttonValue = button.getText();

                    if (Arrays.asList(rightSymbols).contains(buttonValue))
                    {
                        if (buttonValue == "=")
                        {
                            if (A != null)
                            {
                                B = displayLabel.getText();

                                double numA = Double.parseDouble(A);
                                double numB = Double .parseDouble(B);

                                switch (operator)
                                {
                                    case "+" -> displayLabel.setText(removeZeroDecimal(numA + numB));
                                    case "-" -> displayLabel.setText(removeZeroDecimal(numA - numB));
                                    case "×" -> displayLabel.setText(removeZeroDecimal(numA * numB));
                                    case "÷" -> displayLabel.setText(removeZeroDecimal(numA /numB)); 
                                    

                                }
                            }

                        }
                        else if ("+-×÷".contains(buttonValue))
                        {
                            if (operator == null)
                            {
                                //we are going to save the value of A before clicking the operator for the first time
                                A = displayLabel.getText();
                                displayLabel.setText("0");
                                B = "0";
                            }
                            operator = buttonValue; 
                        }

                    }
                    else if (Arrays.asList(topSymbols).contains(buttonValue))
                    {
                        if(buttonValue == "AC")
                        {
                            clearAll();
                            displayLabel.setText("0");

                        }
                        else if (buttonValue == "+/-") 
                        {
                            //getting the text and convert it into a double
                            double numDisplay = Double.parseDouble(displayLabel.getText());

                            numDisplay *= -1;
                            
                            displayLabel.setText(removeZeroDecimal(numDisplay)); 


                        }
                        else if (buttonValue == "%")
                        {
                            //getting the text and convert it into a double
                            double numDisplay = Double.parseDouble(displayLabel.getText());

                            numDisplay /= 100;
                            
                            displayLabel.setText(removeZeroDecimal(numDisplay)); 

                        }

                    }
                    else //for digits or . (decimale value)
                    {
                        if (buttonValue == ".")
                        {
                            //we should check if our displaylabel has already a decimal value (,)
                            if (!displayLabel.getText().contains(buttonValue))
                            {
                                //if we dont have it then we add it 
                                displayLabel.setText(displayLabel.getText()+buttonValue);
                            }

                        }
                        else if ("0123456789".contains(buttonValue))
                        {
                            //at the beginning the screen contains 0 we should replace the value of 0 with the number
                            if (displayLabel.getText() == "0")
                            {
                                displayLabel.setText( buttonValue); 
                            }
                            //else we put  the numbers next to  the existing ones at the screen
                            else 
                            {
                                displayLabel.setText(displayLabel.getText()+buttonValue);
                            }


                        }
                        else if (buttonValue == "√")
                        {
                            double numDisplay = Double.parseDouble(displayLabel.getText());
                            displayLabel.setText(removeZeroDecimal(Math.sqrt(numDisplay)));
                            
                        }

                    }

                } 
            });
        }



    }
    void clearAll()
    {
        A = "0";
        B = null;
        operator = null;
    }
    String removeZeroDecimal(double numDisplay)
    {
        if (numDisplay % 1 == 0)
        {
            return Integer.toString((int) numDisplay);

        }
        return Double.toString(numDisplay);

    }

}
