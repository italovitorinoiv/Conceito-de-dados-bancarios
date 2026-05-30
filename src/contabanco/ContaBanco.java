/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package contabanco;
public class ContaBanco {
    public static void main(String[] args) {
        DadosBancarios p1 = new DadosBancarios(2026);
        p1.setDono ("Italo");
        p1.setNumero(407);
        p1.abrirConta("CC");
        
        DadosBancarios p2 = new DadosBancarios(2126);
        p2.setDono ("Andressa");
        p2.setNumero (297);
        p2.abrirConta("CP");
        
        p1.depositar(158);
        p2.depositar(45);
        
        p2.sacar(200);
        p1.pagarMensalidade();
        p1.estadoatual();
        p2.estadoatual();
    }
    
}
