module se.kth.joseph_solsol.photoeditor {
    requires javafx.controls;
    requires javafx.fxml;


    opens se.kth.joseph_solsol.photoeditor to javafx.fxml;
    exports se.kth.joseph_solsol.photoeditor;
}