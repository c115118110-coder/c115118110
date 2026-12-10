
package mis.javafxscore;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.util.Locale;

public class AppScore extends Application {

    private TextField chineseField;
    private TextField englishField;
    private TextField mathField;

    private Label resultLabel;
    private Label messageLabel;

    private Score score = new Score();

    @Override
    public void start(Stage stage) {

        // 建立標題
        Label title = new Label("三科成績等第計算器");
        title.getStyleClass().add("title");

        // 建立輸入標籤
        Label chineseLabel = new Label("國文成績：");
        Label englishLabel = new Label("英文成績：");
        Label mathLabel = new Label("數學成績：");

        // 建立輸入框
        chineseField = new TextField();
        englishField = new TextField();
        mathField = new TextField();

        chineseField.setPromptText("請輸入國文成績");
        englishField.setPromptText("請輸入英文成績");
        mathField.setPromptText("請輸入數學成績");

        // 建立按鈕
        Button calculateButton = new Button("計算成績");
        calculateButton.getStyleClass().add("calculate-button");

        // 建立結果標籤
        resultLabel = new Label("平均：--    等第：--");
        resultLabel.getStyleClass().add("result");

        messageLabel = new Label("");
        messageLabel.getStyleClass().add("message");

        // 按鈕事件
        calculateButton.setOnAction(e -> calculate());

        // GridPane 排版
        GridPane grid = new GridPane();

        grid.setAlignment(Pos.CENTER);
        grid.setPadding(new Insets(25));
        grid.setHgap(15);
        grid.setVgap(18);

        grid.add(title, 0, 0, 2, 1);

        grid.add(chineseLabel, 0, 1);
        grid.add(chineseField, 1, 1);

        grid.add(englishLabel, 0, 2);
        grid.add(englishField, 1, 2);

        grid.add(mathLabel, 0, 3);
        grid.add(mathField, 1, 3);

        grid.add(calculateButton, 0, 4, 2, 1);
        grid.add(resultLabel, 0, 5, 2, 1);
        grid.add(messageLabel, 0, 6, 2, 1);

        // 按鈕置中
        GridPane.setHalignment(calculateButton,
                javafx.geometry.HPos.CENTER);

        GridPane.setHalignment(title,
                javafx.geometry.HPos.CENTER);

        GridPane.setHalignment(resultLabel,
                javafx.geometry.HPos.CENTER);

        GridPane.setHalignment(messageLabel,
                javafx.geometry.HPos.CENTER);

        // 建立畫面
        Scene scene = new Scene(grid, 420, 420);

        // 載入 CSS
        scene.getStylesheets().add(
                getClass().getResource("/style.css").toExternalForm()
        );

        stage.setTitle("成績等第計算器");
        stage.setScene(scene);
        stage.show();
    }

    // 計算成績
    private void calculate() {

        try {
            // 取得輸入的成績
            int chinese = Integer.parseInt(
                    chineseField.getText().trim());

            int english = Integer.parseInt(
                    englishField.getText().trim());

            int math = Integer.parseInt(
                    mathField.getText().trim());

            // 檢查成績範圍
            if (chinese < 0 || chinese > 100 ||
                english < 0 || english > 100 ||
                math < 0 || math > 100) {

                messageLabel.setText("成績必須介於 0～100！");
                resultLabel.setText("平均：--    等第：--");
                return;
            }

            // 呼叫 Score 計算類別
            score.setScores(chinese, english, math);

            double average = score.getAverage();
            String grade = score.getGrade();

            // 顯示結果
            resultLabel.setText(
                    "平均：" +
                    String.format(Locale.US, "%.1f", average) +
                    "    等第：" + grade
            );

            messageLabel.setText("計算完成！");

        } catch (NumberFormatException e) {

            messageLabel.setText("請輸入數字！");
            resultLabel.setText("平均：--    等第：--");

        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
