package labaKurs;

public class Arrays {
    public static void main(String args[]){
        String [][] userData = {
                {"user1", "12345"},
                {"user2", "abcd"},
                {"user3", "worngPassword"}
        };

        // Array goes into a loop
        for(int i=0; i < userData.length; i++){
            String userName = userData[i][0];
            String password = userData[i][1];
            System.out.println("Test are runnig with ---> User: " + userName + " ,Password: " + password);
            // Testleri istediğimiz gibi yazabiliriz
        }
    }
}
