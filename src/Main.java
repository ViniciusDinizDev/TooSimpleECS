import vini.Entity;
import vini.components.Message;
import vini.components.PerguntaPrintMsg;
import vini.components.PrintMessage;

void main() {
    Entity entidadeTeste = new Entity(
        new Message("Funcionou o teste"), // O dado da mensagem fica separado do componente PrintMessage para outros componentes poderem interagir com ele
        new PrintMessage() // Adiciona a funcionalidade de printar a mensagem separadamente 
    );

    Entity outraEntidade = new Entity(
        new Message("Outro teste"),
        new PerguntaPrintMsg()
    );

    for (;;) { // Em uma implementação real teria uma classe para guardar as entidades e atualizar todas elas de uma vez
        entidadeTeste.update();
        outraEntidade.update();
    }
}