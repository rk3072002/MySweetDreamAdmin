package com.example.mysweetdream.model;

public class User {


    //User data model class
    String namOfOwner, nameOfRestaurant, email, password;


    //firebase data model class access and retrive

public User(String restaurantName, String ownerName, String email){

}

    public User(String namOfOwner, String nameOfRestaurant, String email, String password) {
        this.namOfOwner = namOfOwner;
        this.nameOfRestaurant = nameOfRestaurant;
        this.email = email;
        this.password = password;
    }

    public String getNamOfOwner() {
        return namOfOwner;
    }

    public void setNamOfOwner(String namOfOwner) {
        this.namOfOwner = namOfOwner;
    }

    public String getNameOfRestaurant() {
        return nameOfRestaurant;
    }

    public void setNameOfRestaurant(String nameOfRestaurant) {
        this.nameOfRestaurant = nameOfRestaurant;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}
