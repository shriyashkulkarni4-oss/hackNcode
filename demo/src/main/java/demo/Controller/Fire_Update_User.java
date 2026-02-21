package demo.Controller;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.CollectionReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;

import demo.Model.Login_Page_Control;

public class Fire_Update_User {
    Firestore fire = Login_Page_Control.db;
    String current_uid = CurrentUser.uid;
    // public void updateUserLevel(int level) {
    //         if (CurrentUser.uid == null || CurrentUser.uid.isEmpty()) {
    //             System.out.println("User not logged in.");
    //             return;
    //         }

    //         Map<String, Object> updates = new HashMap<>();
    //         updates.put("level", level);
            
    //         Map<String, Object> learned = new HashMap<>();
    //         learned.put("Basic Java",true);
    //         learned.put("Control Statements",false);
    //         updates.put("topicsLearned",learned);
    //         fire.collection("users").document(CurrentUser.uid).update(updates);
    //         // fire.collection("users").document(CurrentUser.uid).update(learned);
    // }
    public void updateUserProgress(int level, int stars) {
    if (CurrentUser.uid == null || CurrentUser.uid.isEmpty()) {
        System.out.println("User not logged in.");
        return;
    }
    Map<String, Boolean> learnedTopics = new HashMap<>();
    learnedTopics.put("Basic_Java", false);
    learnedTopics.put("Control_Statements", false);
    learnedTopics.put("OOP_Concepts", false); 
    learnedTopics.put("Arrays&Lists",false);
    learnedTopics.put("Function_methods",false);
    switch (level) {
        case 1:
            learnedTopics.put("Basic_Java",true);
            break;
        case 2:
            learnedTopics.put("Control_Statements",true);
            break;
        case 3:
            learnedTopics.put("Function_methods",true);
            break;
        case 4:
            learnedTopics.put("Arrays&Lists",true);
            break;
        case 5:
            learnedTopics.put("OOP_Concepts",true);
        default:
            break;
    }
     // Not yet learned
    Map<String, Object> updates = new HashMap<>();
    updates.put("level", level);

    // Add/Update stars map
    Map<String, Object> starUpdate = new HashMap<>();
    starUpdate.put("stars.level" + level, stars);

    // Add topics learned
    updates.put("topicsLearned", learnedTopics);

    // Merge all updates
    fire.collection("users").document(CurrentUser.uid).update(updates);
    fire.collection("users").document(CurrentUser.uid).update(starUpdate);
}
public Long getLevel() throws InterruptedException, ExecutionException{
    DocumentSnapshot ref = fire.collection("users").document(CurrentUser.uid).get().get();
    System.out.println(ref.getLong("level"));
    return ref.getLong("level");
}
public int getStars(int level) throws InterruptedException, ExecutionException{
    DocumentSnapshot ref = fire.collection("users").document(CurrentUser.uid).get().get();
    Map<String,Long> starsMap = (Map<String,Long>) ref.get("stars");

    Long stars; try{
        stars = starsMap.get("level"+level);
    }catch(Exception e){
        stars = 0L;
    }
    if(stars!=null){
        System.out.println(stars);
        return stars.intValue();
        
    }else{
        return 0;
    }
}



}
