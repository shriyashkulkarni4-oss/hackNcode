package demo.Controller;
import demo.Model.Admin_Control;
import java.util.List;

public class Admin_Controls {
    private final Admin_Control model;
    public Admin_Controls(){
        model =new Admin_Control();
    }
       public void addNewQuestion(String language, String level, String question, List<String> options, String answer) {
        try {
            model.createLevel(language, level); // Ensures level exists
            model.addQuestion(language, level, question, options, answer);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

