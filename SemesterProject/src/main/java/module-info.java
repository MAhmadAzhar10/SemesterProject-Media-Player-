module com.example.semesterproject1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;


    opens com.FrontEnd to javafx.fxml;
    exports com.FrontEnd;
    exports com.BackEnd;
}