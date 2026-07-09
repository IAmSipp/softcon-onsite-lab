package ku.cs.controllers;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import ku.cs.models.Student;
import ku.cs.models.StudentList;
import ku.cs.services.FXRouter;
import ku.cs.services.StudentHardCodeDatasource;

import java.io.IOException;

public class StudentListController {
    @FXML
    private ListView<Student> studentListView;

    @FXML
    private Label idLabel;

    @FXML
    private Label nameLabel;

    @FXML
    private Label scoreLabel;

    @FXML
    private Label gradeLabel;

    @FXML
    private TextField giveScoreTextField;

    @FXML
    private Label errorLabel;

    private StudentList studentList;

    private Student selectedStudent;

    @FXML
    public void initialize() {
        clearErrorText();
        clearStudentInfo();
        loadStudentData();
        setupStudentListView();
        setupSelectionListener();
    }

    private void setupSelectionListener() {
        studentListView.getSelectionModel().selectedItemProperty().addListener(
            new ChangeListener<Student>() {
                @Override
                public void changed(ObservableValue<? extends Student> observable, Student oldValue, Student newValue) {
                    System.out.println("Old Value: " + oldValue);
                    System.out.println("New Value: " + newValue);
                    if (newValue == null) {
                        clearStudentInfo();
                        selectedStudent = null;
                    } else {
                        selectedStudent = newValue;
                        showStudentInfo(newValue);
                    }
                }
            }
        );
    }

    private void showStudentInfo(Student student) {
        idLabel.setText(student.getId());
        nameLabel.setText(student.getName());
        scoreLabel.setText(String.format("%.2f", student.getScore()));
        gradeLabel.setText(student.grade());
    }

    private void clearStudentInfo() {
        idLabel.setText("");
        nameLabel.setText("");
        scoreLabel.setText("");
        gradeLabel.setText("");
    }

    private void setupStudentListView() {
        showList(studentList);
    }

    private void showList(StudentList studentList) {
        studentListView.getItems().clear();
        studentListView.getItems().addAll(studentList.getStudents());
    }

    private void loadStudentData() {
        StudentHardCodeDatasource datasource = new StudentHardCodeDatasource();

        studentList = datasource.readData();
    }

    @FXML
    public void onBackButtonClick() {
        try {
            FXRouter.goTo("hello");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void clearErrorText() {
        errorLabel.setText("");
    }

    public void onGiveScoreButtonClick() {
        if (selectedStudent == null) {
            giveScoreTextField.setText("");
            clearErrorText();
            return;
        }

        String scoreText = giveScoreTextField.getText();
        String errorMessage = "";

        try {
            double score = Double.parseDouble(scoreText);
            studentList.giveScoreToId(selectedStudent.getId(), score);

            showStudentInfo(selectedStudent);
            studentListView.refresh();

        } catch (NumberFormatException exception) {
            errorMessage = "Please insert number value";
            errorLabel.setText(errorMessage);
        } finally {
            if (errorMessage.isEmpty()) {
                giveScoreTextField.setText("");
                errorLabel.setText("");
            }
        }

    }
}
