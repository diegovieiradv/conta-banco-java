public class ContaBanco {

    public ContaBanco(){
        this.setSaldo(0);
        this.setStatus(false);
    }
    public int numConta;
    protected String tipo;
    private String titular;
    private float saldo;
    private boolean status;

    public void estadoAtual(){
        System.out.println("-----------------------------------------------");
        System.out.println("Conta: " + this.getNumConta());
        System.out.println("Tipo: " + this.getTipo());
        System.out.println("Titular: " + this.getTitular());
        System.out.println("Saldo: " + this.getSaldo());
        System.out.println("Status: " + this.getStatus());
    }

    public void abrirConta(String t){
        this.setTipo(t);
        this.setStatus(true);
        if (Boolean.parseBoolean(t = "cc")) {
           this.setSaldo(50);
        } else if (Boolean.parseBoolean(t = "cp")) {
            this.setSaldo(150);
        }
    }
    public void fecharConta(){
      if (this.getSaldo() > 0){
          System.out.println("Conta com saldo, não pode fechar");
      } else if (this.getSaldo() < 0) {
          System.out.println("Conta com débito, não pode fechar");
      } else {
          setStatus(false);
          System.out.println("Conta fechada");
      }
    }
    public void depositar(float v){
       if(this.getStatus()){
           this.setSaldo(this.getSaldo() + v);
           System.out.println("Depósito realizado na conta de " + getTitular());
       } else {
           System.out.println("Conta inativa, não pode depositar");
       }
    }
    public void sacar(float v) {
        if (this.getStatus()) {
            if (this.getSaldo() >= v) {
             this.setSaldo(this.getSaldo() - v);
             System.out.println("Saque realizado na conta de " + getTitular());
            } else {
                System.out.println("Saldo insuficiente");
            }
        } else {
            System.out.println("Conta inativa, não pode sacar");
        }
    }
    public void pagarMensal() {
        int v = 0;

        if (this.getTipo() == "cc") {
            v = 12;
        } else if (this.getTipo() == "cp") {
            v = 20;
        }

        if (this.getStatus()) {
            this.setSaldo(this.getSaldo() - v);
            System.out.println("Pagamento de mensalidade realizado na conta de " + getTitular());
        } else {
            System.out.println("Conta inativa, não pode pagar mensal");
        }
    }

    public int getNumConta() {
        return numConta;
    }

    public void setNumConta(int numConta) {
        this.numConta = numConta;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }

    public boolean getStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}
