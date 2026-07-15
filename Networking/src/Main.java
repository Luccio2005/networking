import service.*;
import gui.LoginFrame;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        Object[] data = DataStore.load();
        UserService userService;
        ConnectionService connectionService;
        PostService postService;
        NotificationService notificationService;

        if (data != null) {
            userService = (UserService) data[0];
            connectionService = (ConnectionService) data[1];
            postService = (PostService) data[2];
            notificationService = (NotificationService) data[3];
        } else {
            userService = new UserService();
            connectionService = new ConnectionService();
            postService = new PostService();
            notificationService = new NotificationService();
        }

        connectionService.setUserService(userService);
        postService.setUserService(userService);

        SwingUtilities.invokeLater(() ->
                new LoginFrame(userService, connectionService, postService, notificationService).setVisible(true)
        );
    }
}