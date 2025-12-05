package Librerias;


/**
    c) Un método recibe como parámetro una frase y su función será
    contar solo las consonantes
    
    Camila Geraldine Guerrero Carrasco     ISIC - 3ero A
 */
public class ContCons
{
    public int ContarConsonante(String txt) {
        int cont=0; //Un contador que cuente las vocales que tiene la palabra
        char letra = ' '; //Es donde se guardara cada letra de la palabra
        //Se hace un ciclo para separar la palabra por letras
        for(int i=0; i<txt.length(); i++){
            letra = txt.charAt(i); //El charAt convierte la cadena en varios char separados y se guardara en letra
            //Aqui comparamos cada char para ver si es una vocal o no, si lo es se cuenta con cont, si no, se omite
            //Aqui cuento vocales con acento y sin acento, tanto mayusculas como minusculas
            if (
                letra == 'b' || letra == 'c' || letra == 'd' || letra == 'f' || letra == 'g' || 
                letra == 'h' || letra == 'j' || letra == 'k' || letra == 'l' || letra == 'm' || 
                letra == 'n' || letra == 'ñ' || letra == 'p' || letra == 'q' || letra == 'r' || 
                letra == 's' || letra == 't' || letra == 'v' || letra == 'w' || letra == 'x' || 
                letra == 'y' || letra == 'z' || letra == 'B' || letra == 'C' || letra == 'D' || 
                letra == 'F' || letra == 'G' || letra == 'H' || letra == 'J' || letra == 'K' || 
                letra == 'L' || letra == 'M' || letra == 'N' || letra == 'Ñ' || letra == 'P' || 
                letra == 'Q' || letra == 'R' || letra == 'S' || letra == 'T' || letra == 'V' || 
                letra == 'W' || letra == 'X' || letra == 'Y' || letra == 'Z'       
            )
            { cont++; }
        }
        return cont;
    }
 
    
    /*public static void main (String[] args) {
        ContCons cv = new ContCons();
        
        System.out.println("El total es: "+cv.ContarConsonante("Hola Mundo"));
        
    }*/
}
