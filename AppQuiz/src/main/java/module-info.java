module com.unc.appquiz {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.unc.appquiz to javafx.fxml;
    exports com.unc.appquiz;
}
