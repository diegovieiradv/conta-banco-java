import java.beans.beancontext.BeanContextMembershipEvent;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("BEM VINDO AO BANCO");


       ContaBanco cb = new ContaBanco();
       cb.abrirConta("cc");
       cb.estadoAtual();

    }

}