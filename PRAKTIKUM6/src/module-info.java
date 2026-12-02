module PRAKTIKUM6 {
	exports application;

	requires javafx.base;
	requires javafx.controls;
	requires javafx.fxml;
	requires javafx.graphics;
	
    opens application to javafx.graphics, javafx.fxml, javafx.base;
}