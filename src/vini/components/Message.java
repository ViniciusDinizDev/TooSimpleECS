package vini.components;

import vini.Entity;

public class Message implements Component{

    public String msg;

    public Message(String msg) {
        this.msg = msg;
    }

    @Override
    public void update(Entity entity) { // Nesse caso esse componente representa apenas dados
    }
    
}
