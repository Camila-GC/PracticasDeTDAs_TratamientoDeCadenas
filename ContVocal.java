package Librerias;


/**
    b) Un método recibe como parámetro una frase y su funcion será
    contar solo las vocales.
    
    Camila Geraldine Guerrero Carrasco     ISIC - 3ero A
 */
public class ContVocal
{
    public int ContarVocal(String txt) {
        int cont=0; //Un contador que cuente las vocales que tiene la palabra
        char letra = ' '; //Es donde se guardara cada letra de la palabra
        //Se hace un ciclo para separar la palabra por letras
        for(int i=0; i<txt.length(); i++){
            letra = txt.charAt(i); //El charAt convierte la cadena en varios char separados y se guardara en letra
            //Aqui comparamos cada char para ver si es una vocal o no, si lo es se cuenta con cont, si no, se omite
            //Aqui cuento vocales con acento y sin acento, tanto mayusculas como minusculas
            if (
              letra=='a' || letra=='e'||letra=='i'||letra=='o'||letra=='u'
            ||letra=='A' || letra=='E'||letra=='I'||letra=='O'||letra=='U'
            ||letra=='á' || letra=='é'||letra=='í'||letra=='ó'||letra=='ú'
            ||letra=='Á' || letra=='É'||letra=='Í'||letra=='Ó'||letra=='Ú'
            )
            { cont++; }
        }
        return cont;
    }
 
    
    /*public static void main (String[] args) {
        ContVocal cv = new ContVocal();
        
        System.out.println("El total es: "+cv.ContarVocal("Hola Mundo"));
        
    }*/
}