package schwimmer.fruityvice;

import javax.swing.*;
import java.awt.*;

import static java.awt.GridBagConstraints.*;

public class FruitFrame extends JFrame {

    private final FruitController fruitController;
    private JLabel imageLabel;
    private JTextField searchField;

    public FruitFrame() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setTitle("Fruit");
        setSize(600, 800);

        setLayout(new GridBagLayout());

        addSearchFields();
        addImageLabel();
        addFruitLabel(1, "Family");
        addFruitLabel(2, "Order");
        addFruitLabel(3, "Genus");
        addFruitLabel(4, "Calories");
        addFruitLabel(5, "Fat");
        addFruitLabel(6, "Sugar");
        addFruitLabel(7, "Carbs");
        addFruitLabel(8, "Protein");

        JLabel familyLabel = addFruitDataLabel(1);
        JLabel orderLabel = addFruitDataLabel(2);
        JLabel genusLabel = addFruitDataLabel(3);
        JLabel caloriesLabel = addFruitDataLabel(4);
        JLabel fatLabel = addFruitDataLabel(5);
        JLabel sugarLabel = addFruitDataLabel(6);
        JLabel carbsLabel = addFruitDataLabel(7);
        JLabel proteinLabel = addFruitDataLabel(8);

        FruityService service = new FruityServiceFactory().create();
        fruitController = new FruitController(
                service,
                searchField,
                imageLabel,
                familyLabel,
                orderLabel,
                genusLabel,
                caloriesLabel,
                fatLabel,
                sugarLabel,
                carbsLabel,
                proteinLabel
        );
    }

    private void addImageLabel() {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = 1;
        c.gridwidth = 2;
        c.gridheight = 8;
        c.weightx = 1;
        c.weighty = 1;
        c.fill = BOTH;
        imageLabel = new JLabel();
        imageLabel.setOpaque(true);
        imageLabel.setBackground(Color.CYAN);
        add(imageLabel, c);
    }

    private void addSearchFields() {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 3;
        c.gridheight = 1;
        c.fill = HORIZONTAL;
        c.weightx = 1;
        c.insets = new Insets(4, 4, 10, 10);
        searchField = new JTextField("Strawberry");
        add(searchField, c);

        c = new GridBagConstraints();
        c.gridx = 3;
        c.gridy = 0;
        c.gridwidth = 1;
        c.gridheight = 1;
        c.insets = new Insets(4, 0, 10, 4);
        JButton searchButton = new JButton("Search");
        searchButton.addActionListener(e -> fruitController.doSearch());
        add(searchButton, c);
    }

    private void addFruitLabel(int gridy, String text) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 2;
        c.gridy = gridy;
        c.gridwidth = 1;
        c.gridheight = 1;
        c.anchor = NORTH;
        c.insets = new Insets(10, 10, 0, 0);
        add(new JLabel(text), c);
    }

    private JLabel addFruitDataLabel(int gridy) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 3;
        c.gridy = gridy;
        c.gridwidth = 1;
        c.gridheight = 1;
        c.anchor = NORTHWEST;
        c.insets = new Insets(10, 6, 10, 0);
        JLabel label = new JLabel();
        add(label, c);
        return label;
    }

    public static void main(String[] args) {
        new FruitFrame().setVisible(true);
    }

}
