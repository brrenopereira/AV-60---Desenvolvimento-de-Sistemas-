module AV60Desenvolvimento {
	requires javafx.controls;
	requires javafx.fxml;
	
	opens application to javafx.graphics;
	opens gui to javafx.fxml;
}
