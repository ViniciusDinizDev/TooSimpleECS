import vini.Entity;
import vini.components.Message;
import vini.components.PrintMessage;

void main() {
    Entity entidadeTeste = new Entity(
        new Message("Funcionou o teste"), // O dado da mensagem fica separado do componente PrintMessage para outros componentes poderem interagir com ele
        new PrintMessage() // Adiciona a funcionalidade de printar a mensagem separadamente 
    );

    for (;;) {
        entidadeTeste.update();
    }
}