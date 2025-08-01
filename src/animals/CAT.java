/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animals;

/**
 *
 * @author 344_04
 */
public class CAT {

    private String anme, species, habitat;
    public void setneme(String paraname) {
        this.anme = paraname;
    }

    public void setspecies(String paraspecies) {
        this.species = paraspecies;
    }

    public void sethabitat(String parahabitat) {
        this.habitat = parahabitat;
    }

    public String getname(){
        return this.anme;
    }
     public String getspecies(){
        return this.species;
    }
      public String gethabitat(){
        return this.habitat;
    }
      public void sound(){
          System.out.println("Meow...");
      }
      public void move(){
          System.out.println("Walk ...");  
      }
      public void introduce(){
          System.out.println("Hello");
          
          System.out.println("I'm s cat myname's"+this.anme+"\n species is "+this.species+"\n 1 live in "+this.habitat);
      }
}

