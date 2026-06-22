package com.dht.utils;

import javafx.scene.control.Alert;

public class MyAlert {
   private static MyAlert instance;
   private Alert alert;
   
   private MyAlert(){
       this.alert = new Alert(Alert.AlertType.INFORMATION);
       alert.setTitle("quizapp");
   }
   
   public static MyAlert getInstance(){
       if(instance==null)
           instance = new MyAlert();
       
       return instance;
   }
   
   public void showAlert(String context){
    this.alert.setContentText(context);
    this.alert.show();
   }
}
