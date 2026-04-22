package schwimmer.fruityvice;

import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

import javax.swing.*;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Random;

public class FruitController {

    private final Random random = new Random();
    private final FruityService service;
    private final JTextField searchField;
    private final JLabel imageLabel;
    private final JLabel familyLabel;
    private final JLabel orderLabel;
    private final JLabel genusLabel;
    private final JLabel caloriesLabel;
    private final JLabel fatLabel;
    private final JLabel sugarLabel;
    private final JLabel carbsLabel;
    private final JLabel proteinLabel;

    public FruitController(
            FruityService service,
            JTextField searchField,
            JLabel imageLabel,
            JLabel familyLabel,
            JLabel orderLabel,
            JLabel genusLabel,
            JLabel caloriesLabel,
            JLabel fatLabel,
            JLabel sugarLabel,
            JLabel carbsLabel,
            JLabel proteinLabel) {
        this.service = service;
        this.searchField = searchField;
        this.imageLabel = imageLabel;
        this.familyLabel = familyLabel;
        this.orderLabel = orderLabel;
        this.genusLabel = genusLabel;
        this.caloriesLabel = caloriesLabel;
        this.fatLabel = fatLabel;
        this.sugarLabel = sugarLabel;
        this.carbsLabel = carbsLabel;
        this.proteinLabel = proteinLabel;
    }

    public void doSearch() {
        String fruitName = searchField.getText();
        Disposable disposable = service.getFruit(fruitName)
                // tells Rx to request the data on a background Thread
                .subscribeOn(Schedulers.io())
                // tells Rx to handle the response on Swing's main Thread
                .observeOn(Schedulers.from(SwingUtilities::invokeLater))
                .subscribe(
                        this::handleResponse,
                        Throwable::printStackTrace);
    }

    private void handleResponse(Fruit fruit) {
        familyLabel.setText(fruit.family());
        orderLabel.setText(fruit.order());
        genusLabel.setText(fruit.genus());
        Nutritions nutritions = fruit.nutritions();
        caloriesLabel.setText(String.valueOf(nutritions.calories()));
        fatLabel.setText(String.valueOf(nutritions.fat()));
        sugarLabel.setText(String.valueOf(nutritions.sugar()));
        carbsLabel.setText(String.valueOf(nutritions.carbohydrates()));
        proteinLabel.setText(String.valueOf(nutritions.protein()));

        try {
            ImageIcon imageIcon = new ImageIcon(new URL("https://picsum.photos/id/" + random.nextInt(100) + "/800/600"));
            imageLabel.setIcon(imageIcon);
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
    }
}
