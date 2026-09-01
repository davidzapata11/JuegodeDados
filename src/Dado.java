import java.util.Random;

import javax.swing.ImageIcon;
import javax.swing.JLabel;

public class Dado {

    private int numero; //encapsulamiento del valor, para ser generado al azar.
    private Random r = new Random();

    public void lanzar(){ //void método no devuelve nada
        numero = r.nextInt(6)+1; //nextInt genera del 0 al anterior al colocado

    }
    
    public void mostrar(JLabel lblDado){
        String rutaImagen="imagenes/"+numero+".jpeg";
        ImageIcon imgDado = new ImageIcon(getClass().getResource(rutaImagen));
        lblDado.setIcon(imgDado);

    }

    public int getNumero() { //getter en Java getCOSOENMAYUSCULAPRIMERALETRA, devuelve el valor de un atributo privado
        return numero;
    }



}
