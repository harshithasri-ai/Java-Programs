
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class TipCalculator extends Application {

    @Override
    public void start(Stage primaryStage) {

        primaryStage.setTitle("Tip Calculator");

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setVgap(8);
        grid.setHgap(10);

        Label billAmountLabel = new Label("Total Bill Amount:");
        TextField billAmountField = new TextField();

        Label tipPercentageLabel = new Label("Tip Percentage:");
        TextField tipPercentageField = new TextField();

        Label peopleLabel = new Label("Number of People:");
        TextField peopleField = new TextField();

        Button calculateButton = new Button("Calculate");

        Label totalTipLabel = new Label("Total Tip:");
        Label totalBillLabel = new Label("Total Bill with Tip:");
        Label amountPerPersonLabel = new Label("Amount per Person:");

        grid.add(billAmountLabel, 0, 0);
        grid.add(billAmountField, 1, 0);

        grid.add(tipPercentageLabel, 0, 1);
        grid.add(tipPercentageField, 1, 1);

        grid.add(peopleLabel, 0, 2);
        grid.add(peopleField, 1, 2);

        grid.add(calculateButton, 0, 3);

        grid.add(totalTipLabel, 0, 4);
        grid.add(totalBillLabel, 0, 5);
        grid.add(amountPerPersonLabel, 0, 6);

        calculateButton.setOnAction(e -> {
            try {
                double billAmount =
                    Double.parseDouble(billAmountField.getText());

                double tipPercentage =
                    Double.parseDouble(tipPercentageField.getText());

                int numberOfPeople =
                    Integer.parseInt(peopleField.getText());

                if (billAmount < 0 || tipPercentage < 0 ||
                    numberOfPeople <= 0) {
                    throw new IllegalArgumentException();
                }

                double totalTip =
                    billAmount * (tipPercentage / 100);

                double totalBill = billAmount + totalTip;

                double amountPerPerson =
                    totalBill / numberOfPeople;

                totalTipLabel.setText(
                    "Total Tip: " + String.format("%.2f", totalTip));

                totalBillLabel.setText(
                    "Total Bill with Tip: " +
                    String.format("%.2f", totalBill));

                amountPerPersonLabel.setText(
                    "Amount per Person: " +
                    String.format("%.2f", amountPerPerson));

            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Input Error");
                alert.setHeaderText("Invalid Input");
                alert.setContentText(
                    "Please enter valid bill, tip and people values.");
                alert.showAndWait();
            }
        });

        Scene scene = new Scene(grid, 400, 300);

        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
