package vini.components;

import java.time.Duration;

import vini.Entity;

public class PrintMessage implements Component {
    @Override
    public void update(Entity entity) {// nesse caso o componente representa apenas um comportamento
        Message messageComp = entity.getComponent(Message.class);
        System.out.println(messageComp.msg);
        try {
            Thread.sleep(Duration.ofSeconds(2));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
