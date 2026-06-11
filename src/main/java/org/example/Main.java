package org.example;

import java.sql.SQLException;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import org.example.Model.*;
import org.example.Service.*;
import org.example.Enum.*;

public class Main {

    private static final Scanner SC = new Scanner(System.in);
    
    private static final ClienteService clienteService = new ClienteService();
    private static final MotoristaService motoristaService = new MotoristaService();
    private static final PedidoService pedidoService = new PedidoService();
    private static final EntregaService entregaService = new EntregaService();
    private static final HistoricoEntregaService historicoService = new HistoricoEntregaService();
    private static final RelatorioService relatorioService = new RelatorioService();

    public static void main(String[] args) {

        boolean Sair = true;

        while (Sair) {

            exibirMenu();

            try {

                int op = SC.nextInt();
                SC.nextLine(); 

                switch (op) {
                    case 1 -> cadastrarCliente();

                    case 2 -> cadastrarMotorista();

                    case 3 -> criarPedido();

                    case 4 -> atribuirPedido();

                    case 5 -> registrarEvento();

                    case 6 -> atualizarStatusEntrega();

                    case 7 -> listarTodasEntregas();

                    case 8 -> relatorioEntregasPorMotorista();

                    case 9 -> relatorioClientesVolume();

                    case 10 -> relatorioPendentesPorEstado();

                    case 11 -> relatorioAtrasadasPorCidade();

                    case 12 -> buscarPedidoPorCpfCnpj();

                    case 13 -> cancelarPedido();

                    case 14 -> excluirEntrega();

                    case 15 -> excluirCliente();

                    case 16 -> excluirMotorista();

                    case 0 -> {
                        System.out.println("Saindo...");
                        Sair = false;
                        System.exit(0);
                    }
                    default -> System.out.println("Opção inválida! Escolha um número de 0 a 16.");
                }

            } catch (InputMismatchException e) {

                System.out.println("Digite apenas números inteiros para o menu.");
                SC.nextLine(); 

            } catch (Exception e) {

                System.out.println("Erro inesperado na operação: " + e.getMessage());
                e.printStackTrace();

            }

        }

    }

    private static void exibirMenu() {

        System.out.println("\n═══════════════════ MENU LOGÍSTICA ══════════════════════");
        System.out.println("1 - Cadastrar Cliente                   2 - Cadastrar Motorista");
        System.out.println("3 - Criar Pedido                        4 - Atribuir Pedido a Motorista (Gerar Entrega)");
        System.out.println("5 - Registrar Evento (Histórico)        6 - Atualizar Status da Entrega");
        System.out.println("7 - Listar Todas as Entregas            8 - Relatório: Entregas por Motorista");
        System.out.println("9 - Relatório: Volume por Cliente       10 - Relatório: Pedidos Pendentes por Estado");
        System.out.println("11 - Relatório: Atrasos por Cidade      12 - Buscar Pedido por CPF/CNPJ");
        System.out.println("13 - Cancelar Pedido                    14 - Excluir Entrega");
        System.out.println("15 - Excluir Cliente                    16 - Excluir Motorista");
        System.out.println("0 - Sair\n");
        System.out.print("Selecione a opção: ");

    }

    private static void cadastrarCliente() throws SQLException {
        System.out.println("\n\n\n\n_________ Cadastrando - Cliente _________ ");
        System.out.print("Nome: "); String nome = SC.nextLine();
        System.out.print("CPF/CNPJ: "); String doc = SC.nextLine();
        System.out.print("Endereço: "); String end = SC.nextLine();
        System.out.print("Cidade: "); String cid = SC.nextLine();
        System.out.print("Estado (ex: SC): "); String est = SC.nextLine();

        Cliente c = new Cliente(nome, doc, end, cid, est);
        clienteService.cadastrar(c);
        System.out.println("Cliente cadastrado!");

    }

    private static void cadastrarMotorista() throws SQLException {

        System.out.println("\n\n\n\n_________ Cadastrando - Motorista _________ ");
        System.out.print("Nome: "); String nome = SC.nextLine();
        System.out.print("CNH: "); String cnh = SC.nextLine();
        System.out.print("Veículo: "); String veic = SC.nextLine();
        System.out.print("Cidade Base: "); String cid = SC.nextLine();

        Motorista m = new Motorista(nome, cnh, veic, cid);
        motoristaService.cadastrar(m);
        System.out.println("Motorista cadastrado!");

    }

    private static void criarPedido() throws SQLException {

        System.out.println("\n\n\n\n_________ Cadastrando - Pedido _________ ");
        mostrarClientesDisponiveis();
        System.out.print("ID do Cliente: "); int cliId = SC.nextInt();
        System.out.print("Volume (m³): "); double vol = SC.nextDouble();
        System.out.print("Peso (kg): "); double peso = SC.nextDouble();
        SC.nextLine(); 

        Pedido p = new Pedido(cliId, java.time.LocalDateTime.now(), vol, peso, StatusPedido.PENDENTE);
        pedidoService.criar(p);
        System.out.println("Status PENDENTE!");

    }

    private static void atribuirPedido() throws SQLException {

        System.out.println("\n\n\n\n_________ Atribuindo - Pedido _________ ");
        mostrarPedidosDisponiveis();
        System.out.print("ID do Pedido: "); int pedId = SC.nextInt();
        
        mostrarMotoristasDisponiveis();
        System.out.print("ID do Motorista: "); int motId = SC.nextInt();
        SC.nextLine();

        entregaService.atribuirPedido(pedId, motId);
        System.out.println("Status do pedido: EM_ROTA.");

    }

    private static void registrarEvento() throws SQLException {

        System.out.println("\n\n\n\n_________ Registrar - Evento _________"); 

        mostrarEntregasDisponiveis();
        System.out.print("ID da Entrega: "); int entId = SC.nextInt();
        SC.nextLine();
        System.out.print("Descrição do Evento: "); String desc = SC.nextLine();

        historicoService.registrarEvento(entId, desc);
        System.out.println("Evento adicionado.");

    }

    private static void atualizarStatusEntrega() throws SQLException {

        System.out.println("\n\n\n\n_________ Atualizar - Status_Entrega _________"); 
        mostrarEntregasDisponiveis();
        System.out.print("ID da Entrega: "); int entId = SC.nextInt();
        SC.nextLine();
        System.out.print("Digite o novo Status (EM_ROTA, ENTREGUE, ATRASADA): "); 
        String statusInput = SC.nextLine();

        StatusEntrega statusEnum = StatusEntrega.fromDesc(statusInput);

        if (statusEnum != null) {

            entregaService.atualizarStatus(entId, statusEnum);
            System.out.println("Status da entrega alterado!");

        } else {

            System.out.println("Erro: Status inválido! Use exatamente: EM_ROTA, ENTREGUE ou ATRASADA.");

        }

    }

    private static void listarTodasEntregas() throws SQLException {

        imprimirLista(relatorioService.listarTodasEntregas(), "TODAS AS ENTREGAS REGISTRADAS");

    }

    private static void relatorioEntregasPorMotorista() throws SQLException {

        imprimirLista(relatorioService.totalEntregasPorMotorista(), "TOTAL DE ENTREGAS POR MOTORISTA");

    }

    private static void relatorioClientesVolume() throws SQLException {

        imprimirLista(relatorioService.clientesComMaiorVolume(), "CLIENTES COM MAIOR VOLUME ENTREGUE");

    }

    private static void relatorioPendentesPorEstado() throws SQLException {

        imprimirLista(relatorioService.pedidosPendentesPorEstado(), "PEDIDOS PENDENTES POR ESTADO (UF)");

    }

    private static void relatorioAtrasadasPorCidade() throws SQLException {

        imprimirLista(relatorioService.entregasAtrasadasPorCidade(), "ENTREGAS ATRASADAS POR CIDADE");

    }

    private static void buscarPedidoPorCpfCnpj() throws SQLException {

        System.out.print("Digite o CPF/CNPJ do Cliente: ");
        String doc = SC.nextLine();
        imprimirLista(pedidoService.buscarPorCpfCnpj(doc), "PEDIDOS LOCALIZADOS");

    }

    private static void cancelarPedido() throws SQLException {

        mostrarPedidosDisponiveis();
        System.out.print("ID do Pedido para Cancelar: ");
        int id = SC.nextInt(); SC.nextLine();
        pedidoService.cancelar(id);
        System.out.println("Pedido alterado para CANCELADO.");

    }

    private static void excluirEntrega() throws SQLException {

        mostrarEntregasDisponiveis();
        System.out.print("ID da Entrega para Excluir: ");
        int id = SC.nextInt(); SC.nextLine();
        entregaService.excluir(id);
        System.out.println("Entrega excluída com sucesso.");

    }

    private static void excluirCliente() throws SQLException {

        mostrarClientesDisponiveis();
        System.out.print("ID do Cliente para Excluir: ");
        int id = SC.nextInt(); SC.nextLine();

        if (!clienteService.excluir(id)) {

            System.out.println("Não é possível remover este cliente. Existem pedidos ativos vinculados.");

        } else {

            System.out.println("Cliente excluído do banco.");

        }

    }

    private static void excluirMotorista() throws SQLException {

        mostrarMotoristasDisponiveis();
        System.out.print("ID do Motorista para Excluir: ");
        int id = SC.nextInt(); SC.nextLine();

        if (!motoristaService.excluir(id)) {

            System.out.println("Não é possível remover o motorista. Ele possui entregas vinculadas.");

        } else {

            System.out.println("Motorista removido do banco.");

        }

    }

    private static void mostrarClientesDisponiveis() throws SQLException {

        System.out.println("\n--- Clientes Cadastrados ---");
        List<String> dados = clienteService.listarDisponiveis();

        if(dados.isEmpty()) {

            System.out.println("[Nenhum cliente no banco]");

        } else {

            dados.forEach(System.out::println);

        }

    }

    private static void mostrarMotoristasDisponiveis() throws SQLException {

        System.out.println("\n--- Motoristas Cadastrados ---");
        List<String> dados = motoristaService.listarDisponiveis();

        if(dados.isEmpty()) {

            System.out.println("[Nenhum motorista no banco]");

        } else {

            dados.forEach(System.out::println);

        }

    }

    private static void mostrarPedidosDisponiveis() throws SQLException {

        System.out.println("\n--- Pedidos Existentes ---");
        List<String> dados = pedidoService.listarDisponiveis();

        if(dados.isEmpty()) {

            System.out.println("[Nenhum pedido no banco]");

        } else {

            dados.forEach(System.out::println);

        }

    }

    private static void mostrarEntregasDisponiveis() throws SQLException {

        System.out.println("\n--- Entregas Ativas/Registradas ---");
        List<String> dados = entregaService.listarDisponiveis();

        if(dados.isEmpty()) {

            System.out.println("[Nenhuma entrega no banco]");

        } else {

            dados.forEach(System.out::println);

        }

    }

    private static void imprimirLista(List<String> itens, String titulo) {

        System.out.println("\n--- " + titulo + " ---");

        if (itens.isEmpty()) {

            System.out.println("Nenhum dado encontrado para este critério.");

        } else {

            itens.forEach(System.out::println);

        }

    }
}