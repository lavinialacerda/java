package projetoFinal;


import java.util.Scanner;


public class codigo {


	public static void main(String[] args) {
		// TODO Auto-generated method stub




        Scanner sc = new Scanner(System.in);


        String senha;
        String login;
        String nomeUser;
        int confPedido;


        // Info Pedido
        String produto = "Disco de Vinil, The Dark Side Of The Moon (1973) - Pink Floyd";
        int quantidade = 1;
        double valor = 223.50;


        // LOGIN
        System.out.println("Insira seu nome completo: ");
        nomeUser = sc.nextLine();


        System.out.println("Insira seu login: ");
        login = sc.next();


        while (!login.equals("user@gmail.com")) {
            System.out.println("Acesso inválido! Digite seu login novamente: ");
            login = sc.next();
        }


        System.out.println("Digite a senha: ");
        senha = sc.next();


        while (!senha.equals("Senai2026")) {
            System.out.println("Senha incorreta! Digite novamente: ");
            senha = sc.next();
        }


        System.out.println("Conta criada! Bem vindo, " + nomeUser);


        // CONFIRMAR PEDIDO
        System.out.println("Confirmar pedido: 1. Não - 2. Sim");
        confPedido = sc.nextInt();


        while (confPedido != 1 && confPedido != 2) {
            System.out.println("Número fora das opções! Digite novamente:");
            confPedido = sc.nextInt();
        }


        if (confPedido == 1) {


            System.out.println("Voltando para a tela de início.");


        } else if (confPedido == 2) {


            System.out.println("Insira seu endereço: ");
            sc.nextLine();
            String endereco = sc.nextLine();


            // MÉTODO DE PAGAMENTO
            System.out.println("Escolha o método de pagamento: ");
            System.out.println("1 - Pix");
            System.out.println("2 - Cartão de crédito");
            System.out.println("3 - Cartão de débito");
            System.out.println("4 - Boleto");


            int pagamento = sc.nextInt();


            while (pagamento < 1 || pagamento > 4) {
                System.out.println("Opção inválida! Escolha novamente:");
                System.out.println("1 - Pix");
                System.out.println("2 - Cartão de crédito");
                System.out.println("3 - Cartão de débito");
                System.out.println("4 - Boleto");
                pagamento = sc.nextInt();
            }


            // PIX
            if (pagamento == 1) {


                System.out.println("\nInformações da sua compra ");
                System.out.println("Nome do cliente: " + nomeUser);
                System.out.println("Produto: " + produto);
                System.out.println("Quantidade: " + quantidade);
                System.out.println("Valor total: R$ " + valor);


                System.out.println("Deseja confirmar seu pedido? ");
                String confirmacao = sc.next();


                while (!confirmacao.equalsIgnoreCase("sim")
                        && !confirmacao.equalsIgnoreCase("não")
                        && !confirmacao.equalsIgnoreCase("nao")) {


                    System.out.println("Resposta inválida! Digite sim ou não:");
                    confirmacao = sc.next();
                }


                if (confirmacao.equalsIgnoreCase("sim")) {


                    System.out.println("Copie o código de pagamento: MC20261101");
                    System.out.println("Digite o código que seu banco fornecerá quando o pagamento for feito.");
                    System.out.println("Código: ");


                    String codigo = sc.next();


                    while (!codigo.equals("0000")) {
                        System.out.println("Código incorreto! Digite novamente:");
                        codigo = sc.next();
                    }


                    System.out.println("Compra confirmada!");


                } else {


                    System.out.println("Voltando para a tela de início.");


                }


            }


            // CARTÃO DE CRÉDITO
            else if (pagamento == 2) {


                System.out.println("Pagamento via cartão de crédito");


                System.out.println("Preencha o nome do cartão: ");
                String nomeCartao = sc.next();


                System.out.println("Preencha o número do cartão: ");
                String numCartao = sc.next();


                while (!numCartao.equals("0000000000000000")) {
                    System.out.println("Número inválido! Digite novamente:");
                    numCartao = sc.next();
                }


                System.out.println("Preencha a data de validade do cartão: ");
                String validadeCartao = sc.next();


                while (!validadeCartao.equals("00/00")) {
                    System.out.println("Data inválida! Digite novamente:");
                    validadeCartao = sc.next();
                }


                System.out.println("Preencha o código de segurança do cartão: ");
                String codigoSeg = sc.next();


                while (!codigoSeg.equals("000")) {
                    System.out.println("Código inválido! Digite novamente:");
                    codigoSeg = sc.next();
                }


                System.out.println("Cartão Registrado. \n");


                // FORMA DE PAGAMENTO
                System.out.println("Insira a forma de pagamento:");
                System.out.println("1 - Crédito à vista: Valor 223,50");
                System.out.println("2 - Crédito Parcelado");


                int formaPagamento = sc.nextInt();


                while (formaPagamento != 1 && formaPagamento != 2) {
                    System.out.println("Opção inválida! Escolha novamente:");
                    System.out.println("1 - Crédito à vista");
                    System.out.println("2 - Crédito Parcelado");
                    formaPagamento = sc.nextInt();
                }


                // CRÉDITO À VISTA
                if (formaPagamento == 1) {


                    System.out.println("Confirmar pagamento? \n1 - Sim\n2 - Não");


                    int confPagamento = sc.nextInt();


                    while (confPagamento != 1 && confPagamento != 2) {
                        System.out.println("Número inválido! Digite novamente:");
                        confPagamento = sc.nextInt();
                    }


                    if (confPagamento == 1) {


                        System.out.println("Compra confirmada! Aguarde sua entrega.");


                    } else {


                        System.out.println("Voltando para tela de início.");


                    }


                }


                // CRÉDITO PARCELADO
                else if (formaPagamento == 2) {


                    System.out.println("\nOpções de parcela");
                    System.out.println("Opção 1: 2 x 111,75");
                    System.out.println("Opção 2: 3 x 74,50");


                    System.out.println("Escolha a opção de parcela:");
                    int parcela = sc.nextInt();


                    while (parcela != 1 && parcela != 2) {
                        System.out.println("Opção inválida! Escolha novamente:");
                        parcela = sc.nextInt();
                    }


                    System.out.println("Confirmar o pagamento? \n1 - Sim\n2 - Não");


                    int confPagamento = sc.nextInt();


                    while (confPagamento != 1 && confPagamento != 2) {
                        System.out.println("Número inválido! Digite novamente:");
                        confPagamento = sc.nextInt();
                    }


                    if (confPagamento == 1) {


                        System.out.println("Compra confirmada! Aguarde sua entrega.\n");
                        System.out.println("Comprovante");
                        System.out.println("Nome do produto: " + produto);


                        if (parcela == 1) {
                            System.out.println("Valor da compra: 2 x 111,75");
                        } else {
                            System.out.println("Valor da compra: 3 x 74,50");
                        }


                        System.out.println("Nome do titular: " + nomeUser);
                        System.out.println("Forma de pagamento: Crédito");


                    } else {


                        System.out.println("Voltando para tela de início.");


                    }


                }


            }


            // CARTÃO DE DÉBITO
            else if (pagamento == 3) {


                System.out.println("Pagamento via cartão de débito");


                System.out.println("Preencha o nome do cartão: ");
                String nomeCartao = sc.next();


                System.out.println("Preencha o número do cartão: ");
                String numCartao = sc.next();


                while (!numCartao.equals("0000000000000000")) {
                    System.out.println("Número inválido! Digite novamente:");
                    numCartao = sc.next();
                }


                System.out.println("Preencha a data de validade do cartão: ");
                String validadeCartao = sc.next();


                while (!validadeCartao.equals("00/00")) {
                    System.out.println("Data inválida! Digite novamente:");
                    validadeCartao = sc.next();
                }


                System.out.println("Preencha o código de segurança do cartão: ");
                String codigoSeg = sc.next();


                while (!codigoSeg.equals("000")) {
                    System.out.println("Código inválido! Digite novamente:");
                    codigoSeg = sc.next();
                }


                System.out.println("Cartão Registrado. \n");


                System.out.println("Pagamento no débito: Valor 223,50");


                System.out.println("Confirmar o pagamento? \n1 - Sim\n2 - Não");


                int confPagamento = sc.nextInt();


                while (confPagamento != 1 && confPagamento != 2) {
                    System.out.println("Número inválido! Digite novamente:");
                    confPagamento = sc.nextInt();
                }


                if (confPagamento == 1) {


                    System.out.println("Compra confirmada! Aguarde sua entrega.\n");


                    System.out.println("Comprovante");
                    System.out.println("Nome do produto: " + produto);
                    System.out.println("Valor da compra: 223,50");
                    System.out.println("Nome do titular: " + nomeUser);
                    System.out.println("Forma de pagamento: Débito");


                } else if (confPagamento == 2) {


                    System.out.println("Voltando para tela de início.");


                }


            }


            // BOLETO
            else if (pagamento == 4) {


                System.out.println("Pagamento via boleto.");
                System.out.println("Nome do titular: " + nomeUser);
                System.out.println("Produto: " + produto);
                System.out.println("Valor: R$ 223.50");
                System.out.println("Número do boleto: 0000 12345 108 0");
                System.out.println("Data de vencimento: 00/00/00");
                System.out.println("Código: ||||||||||");


                System.out.println("\nVocê pode pagar pelo aplicativo do banco, internet banking ou em um estabelecimento autorizado.");


                System.out.println("\nSeu boleto foi gerado com sucesso! Estamos aguardando a confirmação do pagamento.");


                System.out.println("\nStatus: Aguardando pagamento.");


                System.out.println("Anexe o comprovante do seu pagamento aqui: ");
                String comprovante = sc.next();


                System.out.println("Pagamento realizado com sucesso!");


              }

           }

        }
	}