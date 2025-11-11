/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import java.util.ArrayList;

/**
 *
 * @author bacia
 */
public class ListaUsuarios extends ArrayList<usuario>{

    public ListaUsuarios() {
        this.add(new usuario("jaime", "1234"));
        this.add(new usuario("javier", "1234"));
        this.add(new usuario("maria", "1234"));
    }
    
    
}
