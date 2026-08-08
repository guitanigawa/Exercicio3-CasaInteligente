void main(){
    Scanner sc = new Scanner(System.in);
    int opcao;

    do{
        System.out.print("Tipo (1−Lâmpada 2−TV 3−Aspirador, 0−Sair):");
        opcao = sc.nextInt();
        sc.nextLine();

        switch(opcao){
            case 1:
                System.out.print("Comodo: ");
                String comodo = sc.nextLine();
                Lampada lampada = new Lampada(comodo);

                System.out.print("Estado inicial (1−Ligado 0−Desligado): ");
                int estadoInicial_lamp = sc.nextInt();
                sc.nextLine();

                if(estadoInicial_lamp == 1) lampada.ligar();
                else if(estadoInicial_lamp == 0) lampada.desligar();
                else break;

                System.out.print("Operacao (1−Ligar 2−Desligar 3−Estado): ");
                int operacao_lamp = sc.nextInt();
                sc.nextLine();

                if(operacao_lamp == 1) lampada.ligar();
                else if(operacao_lamp == 2) lampada.desligar();

                String estado_msg_lamp = lampada.estaLigado() ? "ligada" : "desligada";
                System.out.println(String.format("Lâmpada do(a) %s: %s", lampada.get_comodo(), estado_msg_lamp));
                break;

            case 2:
                System.out.print("Marca: ");
                String marca = sc.nextLine();
                Televisao televisao  = new Televisao(marca);

                System.out.print("Estado inicial (1−Ligado 0−Desligado): ");
                int estadoInicial_tv = sc.nextInt();
                sc.nextLine();

                if(estadoInicial_tv == 1) televisao.ligar();
                else if(estadoInicial_tv == 0) televisao.desligar();
                else break;

                System.out.print("Operacao (1−Ligar 2−Desligar 3−Estado): ");
                int operacao_tv = sc.nextInt();
                sc.nextLine();

                if(operacao_tv == 1) televisao.ligar();
                else if(operacao_tv == 2) televisao.desligar();

                String estado_msg_tv = televisao.estaLigado() ? "ligada" : "desligada";
                System.out.println(String.format("TV %s: %s", televisao.get_marca(), estado_msg_tv));
                break;

            case 3:
                System.out.print("Nível inicial da bateria: ");
                int nivelBateria = sc.nextInt();
                sc.nextLine();

                if(nivelBateria < 0 || nivelBateria > 100) break;
                AspiradorRobo aspirador = new AspiradorRobo(nivelBateria);

                System.out.print("Estado inicial (1−Ligado 0−Desligado): ");
                int estadoInicial_asp = sc.nextInt();
                sc.nextLine();

                if(estadoInicial_asp == 1) aspirador.ligar();
                else if(estadoInicial_asp == 0) aspirador.desligar();
                else break;

                System.out.print("Operacao (1−Ligar 2−Desligar 3−Estado 4−Recarregar 5−Bateria): ");
                int operacao_asp = sc.nextInt();
                sc.nextLine();

                switch(operacao_asp){
                    case 1:
                        aspirador.ligar();
                        break;

                    case 2:
                        aspirador.desligar();
                        break;

                    case 3:
                        String estado_msg_asp = aspirador.estaLigado() ? "ligada" : "desligada";
                        System.out.println("Aspirador: " + estado_msg_asp);
                        break;

                    case 4:
                        System.out.print("Tempo de recarga em minutos: ");
                        int tempo_recarga = sc.nextInt();
                        sc.nextLine();

                        if(tempo_recarga < 0) break;
                        aspirador.recarregar(tempo_recarga);
                        System.out.println("Bateria do aspirador: " + aspirador.getNivelBateria() + "%");
                        break;

                    case 5:
                        System.out.println("Bateria do aspirador: " + aspirador.getNivelBateria() + "%");
                        break;
                }
                break;

            case 0:
                System.out.println("Encerrando...");
                break;


            default:
                System.out.println("Opção inválida!");
                break;
        }


    } while(opcao != 0);
}