/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package classes;

/**
 *
 * @author Nilton Sousa
 */
public class banco {
    
    private float saldo = 0;
    private float deposita = 0;

    public banco(float saldo) {
        this.saldo = saldo;
    }

    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }

    public float getDeposita() {
        return deposita;
    }

    public void setDeposita(float deposita) {
        this.deposita = deposita;
    }


    
    
}
