package vini.components;

import java.time.Duration;
import java.util.Scanner;

import vini.Entity;

public class PerguntaPrintMsg implements Component {

    @Override
    public void update(Entity entity) {
        Message messageComp = entity.getComponent(Message.class);

        var sc = new Scanner(System.in);
        IO.print("Deseja printar a mensagem? (true | false): ");
        boolean print = sc.nextBoolean();
        sc.close();
        if (print) {
            IO.println(messageComp.msg);
        }
        // Eu sei que esse código é inutil mas acho que serve de exemplo
        try {
            Thread.sleep(Duration.ofSeconds(10));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    
}
