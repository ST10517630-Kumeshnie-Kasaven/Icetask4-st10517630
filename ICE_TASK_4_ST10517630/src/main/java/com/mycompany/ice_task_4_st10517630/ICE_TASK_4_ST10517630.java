package com.mycompany.ice_task_4_st10517630;

import java.util.Scanner;
public class ICE_TASK_4_ST10517630 {

    public static void main(String[] args) {
      Scanner A = new Scanner(System.in);
      
      String[] input = new String[11];
      
        System.out.println("Please enter 10 names: ");
        
        for (int i = 1; i < input.length ; i++) {
            System.out.println("Enter name" +i+ ": ");
            input[i]=A.nextLine();
        }
  
        String resultMessage = checkIndexForJack(input);
        System.out.println("\nResult: " + resultMessage);
    }
          public static String checkIndexForJack(String[] arr){
    if (arr.length > 7){
        if(arr[7].equalsIgnoreCase("Jack")){
            return "There is Jack in the seventh index";
            
        }else {
            return"There is no Jack in the seventh index";
        }
    }
    return "Array too short";
          }
}

    
          