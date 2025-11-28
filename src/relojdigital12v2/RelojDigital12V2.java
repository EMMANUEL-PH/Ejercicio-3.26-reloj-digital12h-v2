package relojdigital12v2;

/**
 * Proyecto version 2 de RelojDisplay
 * Emmanuel Ponc Humildad
 */
public class RelojDigital12V2 
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        ClockDisplay12v2 reloj = new ClockDisplay12v2();

        System.out.println("Hora de inicio: " + reloj.getTime());

        reloj.setTime(0,0);
        System.out.println(reloj.getTime());

        reloj.setTime(12,0);
        System.out.println(reloj.getTime());

        reloj.setTime(16,45);
        System.out.println(reloj.getTime());

        reloj.setTime(23,59);
        System.out.println(reloj.getTime());

        reloj.timeTick();
        System.out.println(reloj.getTime());
    }
}