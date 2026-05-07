/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.awt.Color;
import javax.swing.JOptionPane;
import static view.calculadora.*;


/**
 *
 * @author heartloyalty
 */


public class funcoes_DAO {
    public static int val1=0, val2=0, result = 0;
    public static void sum(){
        val1 = Integer.parseInt(valor1_txt.getText());
        val2 = Integer.parseInt(valor2_txt.getText());
        result = val1 + val2;
        RESULT_TXT.setVisible(true);
        RESULT_TXT.setText(String.valueOf(result));
        RESULT_TXT.setBackground(Color.green);
        
    }
    public static void sub(){
          val1 = Integer.parseInt(valor1_txt.getText());
          val2 = Integer.parseInt(valor2_txt.getText());
       result = val1 - val2;
       RESULT_TXT.setVisible(true);
        RESULT_TXT.setText(String.valueOf(result));
        RESULT_TXT.setBackground(Color.green);
    }
    public static void div(){
        val1 = Integer.parseInt(valor1_txt.getText());
        val2 = Integer.parseInt(valor2_txt.getText());
         result = val1 / val2;
         RESULT_TXT.setVisible(true);
        RESULT_TXT.setText(String.valueOf(result));
        RESULT_TXT.setBackground(Color.green);
    }
    public static void mult(){
         val1 = Integer.parseInt(valor1_txt.getText());
        val2 = Integer.parseInt(valor2_txt.getText());
         result = val1 * val2;
         RESULT_TXT.setVisible(true);
        RESULT_TXT.setText(String.valueOf(result));
        RESULT_TXT.setBackground(Color.green);
        
    }
    public static void clear(){
        valor1_txt.setText("");
        valor2_txt.setText("");
        RESULT_TXT.setText("");
        RESULT_TXT.setBackground(Color.white);
        RESULT_TXT.setVisible(false);
        
    }
    
}
