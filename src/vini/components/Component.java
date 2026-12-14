package vini.components;

import vini.Entity;

// Em um ECS tradicional componentes apenas guardam dados mas para simplificar achei melhor guardar a função aqui
public interface Component {
    public void update(Entity entity);
}
