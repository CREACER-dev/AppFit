/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import java.awt.Dimension;
import java.awt.Toolkit;
import javax.swing.JFrame;

/**
 *
 * @author CREACER
 */
public class ScreenUtils {

    public static Dimension getTamañoPantalla() {
        return Toolkit.getDefaultToolkit().getScreenSize();
    }
    
    public static int getAnchoPantalla() {
        return getTamañoPantalla().width;
    }
    
    public static int getAltoPantalla() {
        return getTamañoPantalla().height;
    }
    
    public static void setCentrar(JFrame Panel) {
        int anchoPantalla = getAnchoPantalla();
        int altoPantalla = getAltoPantalla();
        int anchoPanel = Panel.getWidth();
        int altoPanel = Panel.getHeight();
        
        int nuevaPosAncho = (anchoPantalla - anchoPanel) / 2;
        int nuevaPosAlto = (altoPantalla - altoPanel) / 2;
        
        Panel.setLocation(nuevaPosAncho, nuevaPosAlto);
    }
}
