/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package animals;

import java.util.Scanner;

/**
 *
 * @author 344_04
 */
public class Animals {

    /**
     * @param args the command line arguments
     */
       static int choice = 0;
       static int select = 0;

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        do {
            System.out.println("==============================");
            System.out.println("========animal planet=========");
            System.out.println("==============================");
            System.out.println("[1]Cat");
            System.out.println("[2]bird");
            System.out.println("[3]fish");
            System.out.println("Enter choice");

            switch(choice){
//                case 1:
//                    CAT cat = new CAT();
//                    System.out.print("Enter name: ");
//                    cat.setneme(scan.next());
//                    System.out.print("Enter species");
//                    cat.setneme(scan.next());
//                    System.out.print("Enter Habitat");
//                    cat.setneme(scan.next());
//                     select =0;
//                    while (select <4) {
//                        System.out.println("Enter selection ");
//                        select = scan.nextInt();
//                     if (select == 1) {
//                            cat.introduce();
//                        }else if (select == 2){
//                            cat.sound();
//                        }else if (select == 3) {
//                            cat.move();
//                        }
//                    }
//                    break;
//                case 2:
//                    Bird bird = new Bird ();
//                    System.out.println("Enter Name");
//                    bird.setName(scan.next());
//                    System.out.print("Enter species");
//                    bird.set(scan.next());
//                    System.out.print("Enter Habitat");
//                    bird.setname(scan.next());
//                    break;
//                case 3:
//                    Fish fish = new Fish();
//                    System.out.println("Enter Name");
//                    fish.setName(scan.next());
//                    System.out.print("Enter species");
//                    fish.set(scan.next());
//                    System.out.print("Enter Habitat");
//                    fish.setname(scan.next());
//                    break;
                case 4:
                    System.out.println("invalid your choice");
                    break;

            }
        } while (choice < 4);
        Frog frog = new Frog ("keroro","blueFox","around");
        frog.intruduce();
                           frog.setneme(scan.next());
                     select =0;
                    while (select <4) {
                        System.out.println("Enter selection ");
                        select = scan.nextInt();
                     if (select == 1) {
                            frog.introduce();
                        }else if (select == 2){
                            frog.sound();
                        }else if (select == 3) {
                           frog.move();
                        }
                    }
    }
    

    private static class Bird {

        public Bird() {
        }

        private void setName(String next) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private void set(String next) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private void setname(String next) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
    }
}
