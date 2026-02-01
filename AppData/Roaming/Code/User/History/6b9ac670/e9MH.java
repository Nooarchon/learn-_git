import java.util.Scanner;
 
public class Room {
              static Scanner scan = new Scanner(System.in);
              int pocetOken;
              String popis;
              int vyskaM;
              int sirkaM;
              private String barvaZdi;
              int pocetDveri;
              boolean smartHouse;
              boolean nabytek;
              int delkaM;
              String materialDoor;
              int pocetKusuNabytku;
              int spotrebaEnergie;
              int svetlo;
 
              public int getPocetOken() {
                           return pocetOken;
              }
              public void setPocetOken(int pocetOken) {
                           this.pocetOken = pocetOken;
              }
              public String getPopis() {
                           return popis;
              }
              public void setPopis(String popis) {
                           this.popis = popis;
              }
              public int getVyskaM() {
                           return vyskaM;
              }
              public void setVyskaM(int vyskaM) {
                           this.vyskaM = vyskaM;
              }
              public int getSirkaM() {
                           return sirkaM;
              }
              public void setSirkaM(int sirkaM) {
                           this.sirkaM = sirkaM;
              }
              public String getBarvaZdi() {
                           return barvaZdi;
              }
              public void setBarvaZdi(String barvaZdi) {
                           this.barvaZdi = barvaZdi;
              }
              public boolean isSmartHouse() {
                           return smartHouse;
              }
              public void setSmartHouse(boolean smartHouse) {
                           this.smartHouse = smartHouse;
             
              }
              public boolean getNabytek() {
                           return nabytek;
              }
              public void setNabytek(boolean nabytek) {
                           this.nabytek = nabytek;
              }
              public int getPocetDveri() {
                           return pocetDveri;
              }
              public void setPocetDveri(int pocetDveri) {
                           this.pocetDveri = pocetDveri;
              }
 
              public int getDelkaM() {
                           return delkaM;
              }
              public void setDelkaM(int delkaM) {
                           this.delkaM = delkaM;
              }
              public String getMaterialDoor() {
                           return materialDoor;
              }
              public void setMaterialDoor(String materialDoor) {
                           this.materialDoor = materialDoor;
              }
             
              public int getPocetKusuNabytku() {
                           return pocetKusuNabytku;
              }
              public void setPocetKusuNabytku(int pocetKusuNabytku) {
                           this.pocetKusuNabytku = pocetKusuNabytku;
              }
              public int getSpotrebaEnergie() {
                           return spotrebaEnergie;
              }
              public void setSpotrebaEnergie(int spotrebaEnergie) {
                           this.spotrebaEnergie = spotrebaEnergie;
              }
              public Room(int window, String name, int height, int size, String color, boolean chytryDum,
                                         boolean property, int doors, int length, String materialOfDoor, int vec, int elektrina){
                           pocetOken = window;
                           popis= name;
                           vyskaM=height;
                           sirkaM=size;
                           barvaZdi= color;
                          
                           smartHouse= chytryDum;
                           nabytek= property;
                           pocetDveri= doors;
                           delkaM= length;
                           materialDoor=materialOfDoor;
                                                      pocetKusuNabytku = vec;
                           spotrebaEnergie = elektrina;
}
              public void ventilace(){
                           System.out.println("Ventilace se zapnula");
              }
  
    public void zapnuteSvetlo(int hodiny){
              svetlo = spotrebaEnergie * hodiny;
         System.out.println("Energie utrati "+ spotrebaEnergie + " woltu za hodinu");
         System.out.println("Světlo bylo zapnuté na " + hodiny + " hodiny");
}
    public void teplota(){
                  System.out.println("Už to nehřeje");
}
    public void pustitVodu(){
                  System.out.println("Voda už teče ");
}
                 public void otevriDvere(){
                  System.out.println("Dveře se otevřely");
}
    public void pustitHorkouVodu(){
                  System.out.println("Ted máte horkou vodu");
}
    public void nabijetTechnologie(){
                  System.out.println("Je tu zasuvka pro nabijení");
}
   
    public void vymalujZdi(String jinaBarva){
      // setBarvaZdi("modra");
        barvaZdi = jinaBarva;
              System.out.println("Zed je vymalovaná do " + barvaZdi);
}
    public void koupitNabytek(int newNabytek){
              pocetKusuNabytku = newNabytek;
               System.out.println("Musime koupit " + newNabytek + " nabytku");
}
    public void vypnoutSvetlo(int celek){
     int zbytekEnergie= celek - svetlo;
               System.out.println("Zustalo energie je " + zbytekEnergie + " woltu");
   
    }
    public static void main(String[] args) {
               Scanner scan = new Scanner(System.in);
      Room pracovna = new  Room(2, "cabinet", 20, 50, "bila", false, true, 3, 6, "wood", 5, 6);
    //  pracovna.barvaZdi = "zelena";
     
      pracovna.ventilace();
      pracovna.zapnuteSvetlo(3);
      pracovna.teplota();
      pracovna.pustitVodu();
      pracovna.otevriDvere();
      pracovna.pustitHorkouVodu();
      pracovna.nabijetTechnologie();
      pracovna.vypnoutSvetlo(250);
    
      pracovna.setPocetOken(1);
      System.out.println(pracovna.getPocetOken());
     
      pracovna.setPopis("obyvak");
      System.out.println(pracovna.getPopis());
     
      pracovna.setVyskaM(5);
      System.out.println(pracovna.getVyskaM());
     
      pracovna.setSirkaM(20);
      System.out.println(pracovna.getSirkaM());
     
      System.out.println(pracovna.barvaZdi);
      pracovna.setBarvaZdi("cervena");
      System.out.println(pracovna.getBarvaZdi());
     
      pracovna.setSmartHouse(true);
      System.out.println(pracovna.isSmartHouse());
     
      pracovna.setNabytek(true);
      System.out.println(pracovna.getNabytek());
     
      pracovna.setPocetDveri(3);
      System.out.println(pracovna.getPocetDveri());
     
      pracovna.setDelkaM(15);
      System.out.println(pracovna.getDelkaM());
     
      pracovna.setMaterialDoor("iron");
      System.out.println(pracovna.getMaterialDoor());
     
      pracovna.setPocetKusuNabytku(5);
      System.out.println(pracovna.getPocetKusuNabytku());
     
      pracovna.setSpotrebaEnergie(8);
      System.out.println(pracovna.getSpotrebaEnergie());
     
      
      System.out.println(pracovna.getBarvaZdi());
      System.out.println("Do jake barvy namalujem zed?");
      String jinaBarva=scan.nextLine();
      pracovna.vymalujZdi(jinaBarva);
      System.out.println(pracovna.getBarvaZdi());
     
      
      int newNabytek= scan.nextInt();
      pracovna.koupitNabytek(newNabytek);
      System.out.println(pracovna.getPocetKusuNabytku());
}
}
 
              /*1 tridu pokoj, 10 atributu, 7 metod a 1 konstruktor + gettery a settry
              *    System.out.println(pracovna.getBarvaZdi());
      System.out.println(pracovna.getBarvaZdi()); */
                           