/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package banco;

import classes.Pessoa;
import classes.banco;

import java.util.Scanner;
/**
 *
 * @author Nilton Sousa
 */
public class Banco {

    /**
     * @param args the command line arguments
     */
   
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa("11111111","Nilton","Sousa");
        banco Banco = new banco(2000);
   
        Scanner input = new Scanner(System.in);
        
        while(true){
            
            System.out.println("deseja entrar na conta ? 1 para sim e 2 para não");
            int entrarConta = input.nextInt();
            
            if(entrarConta == 1){
                
                String cpf = pessoa.getCpf();
                String nome = pessoa.getNome();
                String sobreNome = pessoa.getSobreNome();
                
                System.out.println("digite se cpf");
                String cpfPessoa = input.next();
                System.out.println();
                
                if(cpfPessoa.equals(cpf)){
                    
                    System.out.println("muito bem ");
                    System.out.println("você deseja sacar [1] depositar [2] consultar [3] sair [4]");
                    int escolher = input.nextInt();
                    System.out.println();
                    
                    if(escolher == 1){
                        
                        System.out.println("quando deseja sacar ?");
                        float sacar = input.nextFloat();
                        System.out.println();
                        float dinheiroConta = Banco.getSaldo();
                        
                        if(sacar <= dinheiroConta){
                            
                            dinheiroConta -= sacar;
                            Banco.setSaldo(dinheiroConta);
                            System.out.println();
                            System.out.println("você sacou");
                            
                        }       
                    }
                    else if(escolher == 2){
                        
                        System.out.println("digite quanto deseja depositar");
                        float deposito = input.nextFloat();
                        float dinheiroConta = Banco.getSaldo();
                        
                        dinheiroConta += deposito;
                        Banco.setSaldo(dinheiroConta);
                        System.out.println();
                        System.out.println("deposito efetuado com sucesso");
                          
                    }
                    else if(escolher == 3){
                        
                        float Saldo = Banco.getSaldo();
                        System.out.println("seu saldo atual é de : R$ : " + Saldo);
                    }
                    else {
                        System.out.println("obrigado por usar nosso banco , volte sempre");
                        break;
                    }
                }
                
            }
            else if(entrarConta == 2){
                System.out.println("obrigado por usar nosso banco , volte sempre");
                break;
            }
            else{
                System.out.println("valor invalido");
            }
        } 
    }
    
}
