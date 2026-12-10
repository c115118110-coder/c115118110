module mis.javafxscore {
    requires javafx.controls;
    requires javafx.fxml;

    opens mis.javafxscore to javafx.fxml;
    exports mis.javafxscore;
}
