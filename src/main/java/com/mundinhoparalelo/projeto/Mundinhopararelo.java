/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mundinhoparalelo.projeto;

import telas.Login;
import com.formdev.flatlaf.FlatLightLaf;

/**
 *
 * @author bela_
 */
public class Mundinhopararelo {

      public static void main(String[] args) {
        
      FlatLightLaf.setup();
      
      Login telaLogin = new Login();
      telaLogin.setVisible(true);
      
      }
         
            
}
