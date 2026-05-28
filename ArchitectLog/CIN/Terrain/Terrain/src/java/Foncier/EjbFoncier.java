/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Foncier;

import javax.ejb.Remote;

/**
 *
 * @author USER
 */
@Remote
public interface EjbFoncier {
    String sendmessage();
    Terrains getTerrain(String Id);
    
}
