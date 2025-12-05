package Librerias;


/**
    g) Un método que reciba tres argumentos, donde uno de los tres
    será el operador que opere dos valores numéricios, retornando
    dicho resultado a quien lo solicite.
    
    Camila Geraldine Guerrero Carrasco     ISIC - 3ero A
 */
public class OperArit
{
    //El a y b son las cantidades a operar y op es el operador aritmetico
    public float Operador (float a, float b, String op) {
        float res= 0.0f; //El resultado de cada operacion matematica
        //Si el op es igual a cualquiera de esos operadores pues realiza la operacion correspondiente
        if ( op.equals("+")) res = a+b;
        if ( op.equals("-")) res = a-b;
        if ( op.equals("%")) res = a%b;
        if ( op.equals("*")) res = a*b;
        if ( op.equals("/")) res = a/b;
        return res; //Retorna el resultado dependiendo de la operacion, si no elige una, retorna 0.0
    }
    
    
}