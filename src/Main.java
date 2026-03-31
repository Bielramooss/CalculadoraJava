void main(String[] args){
    IO.println("Digite um numero inteiro: ");
    int numero1 = Integer.parseInt(IO.readln());

    IO.println("Digite outro numero inteiro: ");
    int numero2 = Integer.parseInt(IO.readln());

    IO.println("Digite o numero da Operação que deseja realizar. \n1=some\n2=subtração\n3=divisão\n4=multiplicação");
    int operacao = Integer.parseInt(IO.readln());

    float resultado = 0;
    switch (operacao) {
        case 1:
            resultado = numero1 + numero2;
            System.out.println(resultado);
            break;

        case 2:
            resultado = numero1 - numero2;
            System.out.println(resultado);
            break;

        case 3:
            if (numero2 == 0) {
                System.out.println("Não é possivel dividir por zero");
            }else {
                try {
                    resultado = (float) numero1 / numero2;
                    System.out.println(resultado);
                } catch (Exception t) {
                    IO.println("Erro detectado: " + t.getMessage());
                }
            }
            break;

        case 4:
            resultado = numero1 * numero2;
            System.out.println(resultado);
            break;

        default:
            System.out.println("Operação Inválida");
    }

    System.out.println("O resultado é: " + resultado);


}