public class Fahrad{
    private int anzahlGaenge;
    
    public Fahrad(int anzahlGaenge){
        setAnzahlGaenge(anzahlGaenge);
    }
    public Fahrad(){
        setAnzahlGaenge(21);
    }
    
    public int getAnzahlGaenge(){
        return anzahlGaenge;
    }
    public void setAnzahlGaenge(int neuAnzahlGaenge){
        anzahlGaenge = neuAnzahlGaenge;
    }
    
    public void printFahrad(){
        System.out.println("Anzahl der Gaenge betraegt:" + anzahlGaenge);
    }
}