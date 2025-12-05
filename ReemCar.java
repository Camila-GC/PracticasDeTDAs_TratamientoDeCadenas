package Librerias;


/**
    f) Un método que recibe una frase como parámetro y su función
    será buscar una palabra y la cambien cada carácter de esa
    palabra por un carácter especial.
    
    Camila Geraldine Guerrero Carrasco     ISIC - 3ero A
 */
public class ReemCar
{
    //Los parametros son, txt es el texto o frase que el usuario agregara, word es la palabra que desea cambiar
    // y car es el caracter por el que reemplazara la palabra word
    public String ReemCaract (String txt, String word, String car) {
        String s= " ";
        //Se crea el objeto para la clase StringBuilder que ayudara a concatenar los textos
        //Es como, crear el espacio donde se iran poniendo letra por letra hasta formar la palabra
        StringBuilder frase = new StringBuilder();
        
        //Se crea un vector llamado palabras y se usa la funcion split que lo que hace es delimitar un vector con un caracter,
        // Es decir, si tenemos la cadena "Hola.Mundo"" y ponemos split(".") eso quiere decir que dividiremos la cadena en 2
        //usando el . como separador entonces, en vez de tener la cadena ""Hola.Mundo" tenemos "Hola" y "Mundo" y nosotros 
        // Usaremos " " un espacio vacio como separador
        String[] palabras = txt.split(" ");
        
        //Aqui hacemos un for, esto para comparar la n cantidad de palabras que se formaron, con el hola mundo se creo
        // un vector de 2 espacios, entonces recorrera ambos
        for(int i=0; i<palabras.length; i++){
            // dice que si lo que hay en palabras en la posicion i, es igual a la palabra que queremos cambiar
            if (palabras[i].equals(word)) {
                //Se hace un ciclo para si es igual a la palabra a reemplazar, colocar el caracter seleccionado la n cantidad de veces
                //dependiendo el tamaño de la palabra en dicha posicion
                for (int j = 0; j < palabras[i].length(); j++) {
                    frase.append(car);
                }  
                frase.append(" "); //Le dejamos su respectivo espacio una vez complete el tamaño de la palabra con caracteres
            } else {
                frase.append(palabras[i]); // Si no, se deja como estaba
                frase.append(" "); //pero le dejamos su respectivo espacio
            }
            
        }
           
        s = "Texto original: "+txt+"\nTexto cambiado: "+frase;    
        return s;
    }
    
    /*public static void main (String[] args) {
        ReemCar cv = new ReemCar();
        
        cv.ReemCar("Hola Mundo", "Hola", "+");
        
    }*/
}
