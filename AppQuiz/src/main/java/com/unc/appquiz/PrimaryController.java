package com.unc.appquiz;

import MyAlertSingleton.MyAlertSingleton;
import com.unc.appquiz.themes.ThemeTypes;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;

public class PrimaryController implements Initializable {

    
   
    
    @FXML private  ComboBox<ThemeTypes> cbThemes;
    
        @Override
    public void initialize(URL url, ResourceBundle rb) {
this.cbThemes.setItems(FXCollections.observableArrayList(ThemeTypes.values()));  
    }
    
   public void manageQuestions( ActionEvent e ){
      MyAlertSingleton.getInstance().showMsg("comming soon...");
   }
   
    public void Practice( ActionEvent e ){
      MyAlertSingleton.getInstance().showMsg("comming soon...");

   }
     public void exam( ActionEvent e ){
        MyAlertSingleton.getInstance().showMsg("comming soon...");

   }

     public void changeTheme(ActionEvent e){
         switch (this.cbThemes.getSelectionModel().getSelectedItem())
         {
             case DARKMODE:
                 this.cbThemes.getScene().getRoot().getStylesheets().clear();
                 this.cbThemes.getScene().getRoot().getStylesheets().add(App.class.getResource("Dark.css").toExternalForm());
                 break;
             case LIGHTMODE:
                 this.cbThemes.getScene().getRoot().getStylesheets().clear();
                 this.cbThemes.getScene().getRoot().getStylesheets().add(App.class.getResource("Light.css").toExternalForm());
                break;
             default:
                 this.cbThemes.getScene().getRoot().getStylesheets().clear();
                 this.cbThemes.getScene().getRoot().getStylesheets().add(App.class.getResource("Style.css").toExternalForm());
                 break;
                
             
             
         }
     }
}
