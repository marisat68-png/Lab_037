package com.example.lab_037;

public class Note {
    //Attribute
    String title;
    String content;
    String createdData;

    //Method
    void getSummary(){
      System.out.println(title+":"+content+":"+createdData);
    }
}
