package demo.Model;

import com.google.firebase.auth.ExportedUserRecord;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.ListUsersPage;

import demo.Controller.Fire_Update_User;

public class Admin_auth {
    // Start listing users from the beginning, 1000 at a time.
    public static void admin_auth() throws FirebaseAuthException, Exception{
        FirestoreService.initialize();
        ListUsersPage page = FirebaseAuth.getInstance().listUsers(null);
        while (page != null) {
            for (ExportedUserRecord user : page.getValues()) {
                System.out.println("User: " + user.getUid());
            }
        page = page.getNextPage();
        }
        
        // Iterate through all users. This will still retrieve users in batches,
        // buffering no more than 1000 users in memory at a time.
        page = FirebaseAuth.getInstance().listUsers(null);
        for (ExportedUserRecord user : page.iterateAll()) {
        System.out.println("User: " + user.getUid());
        }
    }

    public static void main(String[] args) throws Exception{
        Admin_auth.admin_auth();
        int strs = new Fire_Update_User().getStars(1);
        System.out.println(strs);
    }
}