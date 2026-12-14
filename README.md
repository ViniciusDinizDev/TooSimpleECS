# INFORMAÇÕES

Eu li um pouco sobre o padrão de projeto Decorador (do livro Engenharia de Software Moderna) e do problema de dar funcionalidades extras para classes e poder combinar livremente essas funcionalidades. ECS é outro padrão mais comun em jogos mas que eu acho uma implementação melhor pra resolver esse problema de conbinação de funcionalidades.

Em um Entity Component System (ECS) tem 3 elementos principais: A entidade, componentes e os sistemas (Pra simplificar mais eu deixei de fora os sistemas).
Uma entidade é basicamente um pacote de componentes que pode ter um número arbitrário de componentes, componentes tradicionalmente são apenas dados mas na implementação que eu fiz eles podem ser tanto comportamentos como dados.

Com essa implementação eu acho que entidades(que podem ser qualquer coisa) são mais versáteis e fáceis de implementar, porque cada comportamento é totalmente separado, ou talvez se o termo for correto: desacoplado, e porque entidades tem um número arbitrário de componentes pode-se conbinar qualquer componente e funcionalidade, o que eu acho que resolve o problema do Decorador de uma forma mais elegante e fácil. 