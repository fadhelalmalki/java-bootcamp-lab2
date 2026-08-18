package org.example;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {
    static Scanner s = new Scanner(System.in);
    static Random r = new Random();

    static void main() {

        // For Q1:
//        String[] words = {"cat", "dog", "red", "is", "am"};
//        findLongestWord(words);

        // For Q2:
//        int[] elements = {1, 1, 1, 3, 3, 5};
//        System.out.print("Enter any number display its occurrence: ");
//        int anyNumber = s.nextInt();
//        displayElementOccurrence(elements, anyNumber);

        // For Q3:
//        int[] elements = {1, 4, 17, 7, 25, 3, 100};
//        System.out.print("Please enter k number to find the largest numbers: ");
//        int k = s.nextInt();
//        findKLargest(elements, k);

        // For Q4:
//        int[] myArray = {5, 4, 3, 2, 1};
//        reverseArrayOfIntegers(myArray);

        // For Q5:
//        menuProgram();

        // For Q6:
//        System.out.print("Enter the minimum value of the range: ");
//        int minNum = s.nextInt();
//        System.out.print("Enter the maximum value of the range: ");
//        int maxNum = s.nextInt();
//        System.out.print("Enter the number of random numbers to generate: ");
//        int generatedNum = s.nextInt();
//
//        if(generatedNum < 0 || minNum > maxNum){
//            System.out.println("not acceptable input");
//        } else{
//            System.out.println("Random numbers within the specified range:");
//            for(int i =0 ; i < generatedNum ; i++){
//                System.out.print(generateRandomNumber(minNum, maxNum) + " ");
//            }
//        }

        // For Q7:
//        System.out.println("Enter a password: ");
//        String password = s.nextLine();
//        checkPasswordStrength(password);

        // For Q8:
//        System.out.print("Enter the number of Fibonacci terms to generate: ");
//        int febTerms = s.nextInt();
//
//        if (febTerms <= 0) {
//            System.out.println("Please enter a valid number");
//        } else {
//            generateFibonacciSequence(febTerms);
//        }

    }

    // Q1: To find the longest word
//    static void findLongestWord(String[] words){
//        int longestWordLength = 0;
//        for(int i = 0 ; i < words.length ; i++){
//            if(words[i].length() > longestWordLength){
//                longestWordLength = words[i].length();
//            }
//        }
//
//        for(int i = 0 ; i < words.length ; i++){
//            if(words[i].length() == longestWordLength){
//                System.out.print(words[i] + " ");
//            }
//        }
//    }

    // Q2: To display number of element occurrences of an element in the array
//    static void displayElementOccurrence(int[] elements, int anyNumber){
//        int counter = 0;
//        for(int i = 0 ; i < elements.length ; i++){
//            if(elements[i] == anyNumber){
//                counter++;
//            }
//        }
//        System.out.println(anyNumber + " occurs " + counter + " times");
//    }


    // Q3: To find k largest elements in a given array
//    static void findKLargest(int[] elements, int k){
//        Arrays.sort(elements);
//
//        System.out.println(k + " largest elements of the said array are: ");
//        for(int i = elements.length - 1 ;  i >= elements.length - k ; i--){
//            System.out.print(elements[i] + " ");
//        }
//    }


    // Q4: To reverse an array of integers
//    static void reverseArrayOfIntegers(int[] myArray){
//        for(int i = 0 ; i < myArray.length / 2 ; i++){
//            int container = myArray[i];
//            myArray[i] = myArray[myArray.length - 1 - i];
//            myArray[myArray.length - 1 - i] = container;
//        }
//        System.out.println("Reversed Array:");
//        for(int intNum : myArray){
//            System.out.print(intNum + " ");
//        }
//    }

    // Q5: A menu program
//    static void menuProgram(){
//
//        int[] myArray = null;
//        while(true){
//
//            System.out.println("\n1. Accept elements of an array");
//            System.out.println("2. Display elements of an array");
//            System.out.println("3. Search the element within array");
//            System.out.println("4. Sort the array");
//            System.out.println("5. To Stop");
//
//            System.out.print("Please input a number: ");
//            int choice = s.nextInt();
//
//            switch (choice) {
//                case 1:
//                    System.out.print("Input size of an array: ");
//                    int arraySize = s.nextInt();
//                    myArray = new int[arraySize];
//                    for(int i = 0 ; i < myArray.length ; i++){
//                        System.out.println("Please enter a number at index " + i);
//                        myArray[i] = s.nextInt();
//                    }
//                    break;
//                case 2:
//                    if (myArray == null) {
//                        System.out.println("Please first input an array using choice 1");
//                    } else {
//                        System.out.println("The elements of the array:");
//
//                        for (int i = 0; i < myArray.length; i++) {
//                            System.out.print(myArray[i] + " ");
//                        }
//                    }
//                    break;
//                case 3:
//                    if (myArray == null) {
//                        System.out.println("Please first input an array using choice 1");
//                    } else {
//                        System.out.print("Enter the element to search: ");
//                        int search = s.nextInt();
//
//                        boolean found = false;
//
//                        for (int i = 0; i < myArray.length; i++) {
//                            if (myArray[i] == search) {
//                                System.out.println(search + " it is found at index " + i);
//                                found = true;
//                            }
//                        }
//
//                        if (!found) {
//                            System.out.println(search + " the element was not found.");
//                        }
//                    }
//                    break;
//                case 4:
//                    if (myArray == null) {
//                        System.out.println("Please first input an array using choice 1");
//                    } else {
//                        Arrays.sort(myArray);
//                        System.out.println("The sorted array: " + Arrays.toString(myArray));
//                    }
//                    break;
//
//                case 5:
//                    System.out.println("The program is stopped.");
//                    return;
//
//                default:
//                    System.out.println("Enter another valid choice!");
//            }
//        }
//    }

    // Q6: To generate a random number within a given range
//    static int generateRandomNumber(int minNum, int maxNum){
//        return r.nextInt(maxNum - minNum + 1) + minNum;
//    }

    // Q7: To check strength of a password

//    static int checkLength(String password){
//        if(password.length() <= 5){
//            return 0;
//        } else if(password.length() <= 7){
//            return 2;
//        } else{
//            return 3;
//        }
//    }
//
//    static int checkSpecialCharacters(String password){
//        for(int i = 0; i < password.length(); i++){
//            char c = password.charAt(i);
//            if(!Character.isLetterOrDigit(c)){
//                return 2;
//            }
//        }
//        return 0;
//    }
//
//    static int checkUpperCaseLowerCase(String password){
//        boolean hasUC = false;
//        boolean hasLC = false;
//        for(int i =0 ; i < password.length() ; i++){
//            char c =password.charAt(i);
//            if(Character.isUpperCase(c)){
//                hasUC = true;
//            }
//            if(Character.isLowerCase(c)){
//                hasLC = true;
//            }
//        }
//        if(hasUC && hasLC){
//            return 3;
//        }
//        return 0;
//    }

//    static void checkPasswordStrength(String password){
//        int totalScore = 0;
//
//        totalScore += checkLength(password);
//        totalScore += checkSpecialCharacters(password);
//        totalScore += checkUpperCaseLowerCase(password);
//
//        System.out.println("The total score is: " + totalScore);
//
//        if(totalScore >= 8){
//            System.out.println("The password is strong");
//        }else if(totalScore >= 5){
//            System.out.println("The password is moderately strong");
//        }else{
//            System.out.println("The password is weak");
//        }
//    }


    // Q8: To generate Fibonacci sequence
//    static void generateFibonacciSequence(int febTerms) {
//        int firstNum = 0;
//        int secondNum = 1;
//
//        System.out.println("Fibonacci sequence with " + febTerms + " terms:");
//
//        for (int i = 1; i <= febTerms; i++) {
//            System.out.print(firstNum + " ");
//
//            int nextNum = firstNum + secondNum;
//            firstNum = secondNum;
//            secondNum = nextNum;
//        }
//    }

}
