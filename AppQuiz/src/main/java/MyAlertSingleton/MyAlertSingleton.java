/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MyAlertSingleton;

import javafx.scene.control.Alert;

/**
 *
 * @author admin
 */
public class MyAlertSingleton {
    private static MyAlertSingleton instance;
    private Alert alert;
    
    private MyAlertSingleton ()
    {
        this.alert= new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("quizapp");
        alert.setHeaderText("quizapp");
    }
    
    public static MyAlertSingleton getInstance(){
        if(instance == null)
            instance = new MyAlertSingleton();
        
        return instance;
        
    }

    public void showMsg(String s) {
       alert.setContentText(s); // Gán nội dung thông báo
        alert.show();       // Hiển thị và đợi người dùng bấm OK
    }
}
