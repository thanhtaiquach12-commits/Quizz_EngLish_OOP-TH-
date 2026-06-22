module com.thanhtai.quizapp {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.thanhtai.quizapp to javafx.fxml;
    exports com.thanhtai.quizapp;
}
