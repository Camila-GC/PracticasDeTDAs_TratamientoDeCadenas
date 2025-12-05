package Librerias;


/**
    d) Un método que recibe una frase como parámetro y su función
    será cambiar las vocales por números (a = 1, e = 2, i = 3, o = 4, u
    = 5), tanto mayúsculas como minúsculas.
    
    Camila Geraldine Guerrero Carrasco     ISIC - 3ero A
 */
public class CambiarVocal
{
    
    public String CambiarVoc (String txt) {
        char letra = ' ';
        String s = "";
        //Se crea el objeto para la clase StringBuilder que ayudara a concatenar los textos
        //Es como, crear el espacio donde se iran poniendo letra por letra hasta formar la palabra
        StringBuilder frase = new StringBuilder(); 
        for(int i=0; i<txt.length(); i++){
            letra = txt.charAt(i); //Para separar la frase
            
            //Si es alguna de las vocales de aqui, a la frase, se le agregara el numero correspondiente de la vocal,
            //Si no es una vocal, simplemente agrega el caracter que era, probablemente consonante y asi se formara la
            //palabra completa por pedacitos
            if (letra == 'a' || letra == 'A' || letra == 'á' || letra == 'Á') {
                frase.append('1');
            } else if (letra == 'e' || letra == 'E' || letra == 'é' || letra == 'É') {
                frase.append('2');
            } else if (letra == 'i' || letra == 'I' || letra == 'í' || letra == 'Í') {
                frase.append('3');
            } else if (letra == 'o' || letra == 'O' || letra == 'ó' || letra == 'Ó') {
                frase.append('4');
            } else if (letra == 'u' || letra == 'U' || letra == 'ú' || letra == 'Ú') {
                frase.append('5');
            } else {
                // Solo si no es ninguna de las vocales se pone la letra normal
                frase.append(letra);
            }
        }
           s= "El texto original es: "+txt+"\n El texto cambiado es: "+frase;
           
        return s; //Se imprime la frase reconstruida
        
    }
    
    /*public static void main (String[] args) {
        CambiarVocal cv = new CambiarVocal();
        
        cv.CambiarVoc("Hola Mundo");
        
    }*/
}