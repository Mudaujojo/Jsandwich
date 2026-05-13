/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package jsandwich.java;

/**
 *
 * @author Jojo
 */
// JSandwich.java
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class JSandwich extends JFrame implements ActionListener {
    // GUI components
    private JList<String> ingredientList;
    private JList<String> breadList;
    private JLabel priceLabel;
    private JButton orderButton;

    // Ingredient options with prices
    private String[] ingredients = {"Chicken - $5.00", "Beef - $6.50", "Veggie - $4.00"};
    private double[] ingredientPrices = {5.00, 6.50, 4.00};

    // Bread options
    private String[] breads = {"White", "Rye", "Whole Wheat"};

    public JSandwich() {
        super("Sublime Sandwich Shop");

        // Create lists
        ingredientList = new JList<>(ingredients);
        breadList = new JList<>(breads);

        ingredientList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        breadList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Labels and button
        priceLabel = new JLabel("Select your sandwich and bread.");
        orderButton = new JButton("Place Order");
        orderButton.addActionListener(this);

        // Layout
        setLayout(new Flow
