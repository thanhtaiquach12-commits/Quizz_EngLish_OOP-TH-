package com.thanhtai.quizapp;

import com.dht.utils.MyAlert;
import com.dht.utils.theme.DarkFactory;
import com.dht.utils.theme.DefaultFactory;
import com.dht.utils.theme.LightFactory;
import com.dht.utils.theme.ThemeManager;
import com.dht.utils.theme.themeType;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;

public class PrimaryController implements Initializable{
    @FXML  private ComboBox<themeType> cbThemes;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        this.cbThemes.setItems(FXCollections.observableArrayList(themeType.values()));
    }
    
    public void manageQuestions(ActionEvent e){
        MyAlert.getInstance().showAlert("Coming soon...");
    }
    
    public void practise(ActionEvent e){
        MyAlert.getInstance().showAlert("Coming soon...");
    }
    
    public void exam(ActionEvent e){
        MyAlert.getInstance().showAlert("Coming soon...");
    }

    public void changeThemes(ActionEvent e){
        this.cbThemes.getSelectionModel().getSelectedItem().updateThemes(this.cbThemes.getScene());
    }
    
}
