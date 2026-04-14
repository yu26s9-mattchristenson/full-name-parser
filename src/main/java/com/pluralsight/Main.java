package com.pluralsight;

public class Main {
    public static void main(){

        String fullname = "Matt W Christenson";
        //String fullname2 = "Matt W Christenson";

        int indexOfFirstSpace = fullname.indexOf(" ");

        System.out.println(indexOfFirstSpace);

        String firstName = fullname.substring(0,indexOfFirstSpace);

        String endPartOfName = fullname.substring(indexOfFirstSpace + 1);

        String middleName;
        String lastName;

        int indexOfNewSpace = endPartOfName.indexOf(" ");
        if(indexOfNewSpace < 0){
            lastName = endPartOfName;
            middleName = "";
        }
        else{
            middleName = endPartOfName.substring(0, indexOfNewSpace);
            lastName = endPartOfName.substring(indexOfNewSpace + 1);
        }





        System.out.println("First Name: " + firstName);
        System.out.println("Middle Name: " + middleName);
        System.out.println("Last Name: " + lastName);



    }
}
