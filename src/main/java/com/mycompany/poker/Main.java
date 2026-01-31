/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author 81197
 */
public class Main {
     public static void main(String[] args) {

        Deck deck = new Deck();

        deck.shuffle();

        System.out.println("\n--- HEAD---");
        deck.head();

        System.out.println("\n--- PICK---");
        deck.pick();

        System.out.println("\n--- HAND ---");
        deck.hand();
    }
}

