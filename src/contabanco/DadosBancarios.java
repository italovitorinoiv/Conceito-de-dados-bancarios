/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package contabanco;


public class DadosBancarios {
    public int numero; 
    protected String tipo;
    private String dono;
    private float saldo;
    private boolean status;

    public void estadoatual(){
        System.out.println("-------------------------");
        System.out.println("CONTA: "+ this.getNumero( ));
        System.out.println("TIPO: "+ this.getTipo());
        System.out.println("DONO: "+ this.getDono());
        System.out.println("SALDO: " + this.getSaldo());
        System.out.println("STATUS: " + this.isStatus());
        System.out.println("-------------------------");
    }
    
    public DadosBancarios(int numero) {
        this.numero = numero;
        this.setSaldo(0.0f);
        this.setStatus(false);
    }
    
    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getDono() {
        return dono;
    }

    public void setDono(String dono) {
        this.dono = dono;
    }

    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void abrirConta(String t){
        this.setTipo(t);
        this.setStatus(true);
        if ("CC".equals(t)) {
            this.saldo = 50;
        } else if ("CP".equals(t)) {
        this.saldo = 150;
            System.out.println("Conta aberta com sucesso ");
        }
       
    
}
    public void fecharConta(){
        if (this.getSaldo ()> 0) {
            System.out.println("A conta nao pode ser fechada por que ainda tem saldo");
        } else if (this.getSaldo() < 0){
            System.out.println("Conta nao pode ser fechada tem saldo pendente");
        }else {
            this.setStatus(false);
            System.out.println("CONTA FECHADA COM SUCESSO ");
        }
        
        
    }
    public void depositar(float v){
        if (this.status==true) {
           //this.saldo=this.saldo + v;
           this.setSaldo(this.getSaldo() + v);
            System.out.println("DEPOSITO REALIZADO COM SUCESSO");
        } else {
                System.out.println("IMPOSSIVEL DEPOSITAR ");
        }
        
    }
    public void sacar(float v){
        if (this.isStatus()) {
        if (this.getSaldo() >= v ){
            this.setSaldo(this.getSaldo() - v);           
            System.out.println("SAQUE REALIZADO NA CONTA DE "+ this.getDono());
        } else {             
                System.out.println("SALDO INSUFICIENTE");
            }
        }else{
            System.out.println("IMPOSSIVEL SACAR: CONTA FECHADA");
        }       
        }
        
    public void pagarMensalidade(){
       float v=0;
        if (this.getTipo() == "CC") {
            v = 12;
            
        } else if
            ("CP" == (this.getTipo())) {
                v = 20;
                        }
        if (this.isStatus()) {
            if(this.getSaldo() >=v){
                    this.setSaldo(this.getSaldo() - v);
                    System.out.println("MENSLIDADE PAGA COM SUCESSo");
            } else { 
                    System.out.println("SALDO INSUFICIENTE");
            }
        }else{
            System.out.println("IMPOSSIVEL PAGAR: CONTA FECHADA");
        }
        }
}

    




