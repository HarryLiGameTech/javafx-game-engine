module com.e613.fxge {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.logging;
    requires org.apache.logging.log4j;
    requires static lombok;
    requires static commons.math3;

    opens com.e613.fxge to javafx.fxml;
    opens com.e613.fxge.main.controller to javafx.fxml;
    opens com.e613.fxge.main.game to javafx.fxml;
    opens com.e613.fxge.main.model to javafx.fxml;
    opens com.e613.fxge.main.view to javafx.fxml;
    exports com.e613.fxge;

    exports com.e613.fxge.engine;
    exports com.e613.fxge.level;

}
