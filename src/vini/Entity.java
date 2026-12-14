package vini;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import vini.components.Component;

// A entidade tem como única responsabilidade guardar componentes e rodar os componentes
public class Entity {
    private List<Component> components;

    public Entity(){
        components = new ArrayList<>();
    }
    
    public Entity(Component... components){
        this.components = new ArrayList<>(Arrays.asList(components));
    }

    public void update() {
        for (var c : components) {
            c.update(this);
        }
    }

    public void addComponent(Component c){
        if (!hasComponent(c.getClass())) {
            components.add(c);
        }
    }

    public void removeComponent(Class<? extends Component> type){
        if (hasComponent(type)) {
            for (var c : components) {
                if (type.isInstance(c)) {
                    components.remove(c);
                    return;
                }
            }
        }
    }

    public <T extends Component> T getComponent(Class<T> type) {
        for (var c : components) {
            if (type.isInstance(c)) {
                return type.cast(c);
            }
        }
        return null;
    }

    public boolean hasComponent(Class<? extends Component> type){
        for (var c : components) {
            if (type.isInstance(c)) {
                return true;
            }
        }
        return false;
    }
}

