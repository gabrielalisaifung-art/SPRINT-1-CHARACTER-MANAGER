
package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;

public class Main {

    public static void main(String[] args) {

        // Membuat objek karakter
        Character character1 = new Character(
            "Arjuna",
            CharacterType.WARRIOR,
            5
        );

        Character character2 = new Character(
            "Merlin",
            CharacterType.MAGE,
            3
        );

        Character character3 = new Character(
            "Athena",
            CharacterType.ARCHER,
            4
        );

        // Menampilkan data karakter
        System.out.println("===== DATA KARAKTER =====");

        System.out.println(character1);
        System.out.println(character2);
        System.out.println(character3);

        // Demonstrasi getter mana
        System.out.println("\n===== DEMO MANA =====");

        System.out.println(
            "Mana awal Arjuna: " + character1.getMana()
        );

        // Demonstrasi setter mana
        character1.setMana(150);

        System.out.println(
            "Mana setelah diubah: " + character1.getMana()
        );

        // Demonstrasi validasi mana negatif
        System.out.println("\n===== VALIDASI MANA =====");

        try {
            character1.setMana(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Demonstrasi isAlive
        System.out.println("\n===== CEK STATUS =====");

        System.out.println(
            "Apakah Arjuna hidup? " + character1.isAlive()
        );

        // Mengubah HP menjadi 0
        character1.setHitPoints(0);

        System.out.println(
            "Apakah Arjuna hidup setelah HP 0? "
            + character1.isAlive()
        );

        // Demonstrasi levelUp
        System.out.println("\n===== LEVEL UP =====");

        System.out.println("Level sebelum: " + character2.getLevel());

        character2.levelUp();

        System.out.println("Level sesudah: " + character2.getLevel());

        // Menampilkan data akhir
        System.out.println("\n===== DATA AKHIR =====");

        System.out.println(character1);
        System.out.println(character2);
        System.out.println(character3);
    }
}
