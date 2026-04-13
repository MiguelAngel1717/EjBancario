public class Cuenta {
    private String numero;
    private String titular;
    private float saldo;

    public Cuenta(String numero, String titular, float saldo){
        this.numero=numero;
        this.titular=titular;
        this.saldo=saldo;
    }

    public void setTitular(String titular){
        this.titular=titular;
    }

    public String getTitular(){
        return titular;
    }

    public float getSaldo() {
        return saldo;
    }

    public void retirar(float cantidad){
        if(cantidad<=0) {
            System.out.println("no se puede retirar fondos negativos");
        }else {
            if (saldo >= cantidad) {
                saldo = saldo - cantidad;
                System.out.println("se retiro correctamente");
                System.out.println("su nuevo saldo es " + saldo);
            }else{
                System.out.println("no puede retirar la cantidad");
                System.out.println("saldo insuficiente");
                System.out.println("saldo actual: "+getSaldo());
            }
        }
    }
}
