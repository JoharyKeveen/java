/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Finance;

import java.sql.SQLException;
import javax.ejb.Remote;

/**
 *
 * @author USER
 */
@Remote 
public interface EjbFinance {
    String message();
    String getConnectionInfo();
    Banque getBanqueByID(String Id);
    String hello();
}
