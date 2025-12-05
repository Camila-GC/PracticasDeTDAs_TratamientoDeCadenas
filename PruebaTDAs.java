
/**
    2) Una clase que invoque el paquete y utilice la librería y pruebe cada
    uno de los métodos (TDA).    
    Camila Geraldine Guerrero Carrasco     ISIC - 3ero A
 */

import javax.swing.JOptionPane; 
import Librerias.*;
public class PruebaTDAs
{
    public String PedirTexto(String s){
        return JOptionPane.showInputDialog(null,"Digite "+s);
    }
    
    public float PedirDato(String s)
    {
        return Float.parseFloat(JOptionPane.showInputDialog(null,"Digite "+s)); 
    }
    
    public void MenuOpc () {
        String[] opciones = {"Cta Vocal", "Cta const", "Cambia Voc", "Cambia Pal", "Cambia Car",  "Arit", "Salir"};
        int opc = 0;
        String cad = ""; 
        
        ContVocal ctaV = new ContVocal();
        ContCons ctaC = new ContCons();
        CambiarVocal CamV = new CambiarVocal();
        ReemPal rp = new ReemPal();
        ReemCar rc = new ReemCar();
        OperArit Arit = new OperArit();
        
        do
        {
            opc = JOptionPane.showOptionDialog(null, "Seleccione una opción", "Menu de Opciones", 1, 1, null, opciones, opciones[0]);
            switch (opc){
                case 0: //La opcion de contar vocales
                    String s = PedirTexto("la frase"); 
                    JOptionPane.showMessageDialog(null,"La frase es: "+s+
                                                    "\nLa cantidad de vocales que tiene es: "+ctaV.ContarVocal(s));
                    break;
                
                case 1: //La opcion de contar consonantes
                    String S = PedirTexto("la frase"); 
                    JOptionPane.showMessageDialog(null,"La frase es: "+S+ 
                                                    "\nLa cantidad de consonates que tiene es: "+ctaC.ContarConsonante(S));
                    break;
                case 2: // La opcion que cambia vocales por letras
                    JOptionPane.showMessageDialog(null,CamV.CambiarVoc(PedirTexto("la frase")));
                    break;
                case 3: //La opcion que de una frase, cambia una palabra por otra
                    JOptionPane.showMessageDialog(null,rp.ReemWord(PedirTexto("la frase"), 
                                                PedirTexto("la palabra a buscar"), PedirTexto("la nueva palabra") ));
                    break;
                case 4: //La opcion que de una frase, cambia una palabra por caracteres especificos
                    JOptionPane.showMessageDialog(null,rc.ReemCaract(PedirTexto("la frase"), 
                                                PedirTexto("la palabra a buscar"), PedirTexto("el caracter para reemplazar") ));
                    break;
                case 5: //Opcion que si ingresas 2 valores y el operador, te genera la operacion deseada
                    float a = PedirDato(" el primer valor");
                    float b= PedirDato(" el segundo valor");
                    String o= PedirTexto("el operador");
                    JOptionPane.showMessageDialog(null, "La operacion es: "+a+o+b+"\nEl resultado de la operación es: "+Arit.Operador(a,
                                                b, o));
                    break;
                }
        }while(opc!=6);
        
    }
    
    public static void main (String[] args) {
        PruebaTDAs ptda = new PruebaTDAs();
        
        ptda.MenuOpc();
    }
}