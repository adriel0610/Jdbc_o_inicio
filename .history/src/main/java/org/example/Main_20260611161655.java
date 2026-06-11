package org.example;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import org.example.DAO.*;
import org.example.Model.*;

public class Main {

    private static final Scanner SC = new Scanner(System.in);
    
    // Instanciando os DAOs que serão consumidos diretamente
    private static final ClienteDAO clienteDAO = new ClienteDAO();
    private static final MotoristaDAO motoristaDAO = new MotoristaDAO();
    private static final PedidoDAO pedidoDAO = new PedidoDAO();
    private static final EntregaDAO entregaDAO = new EntregaDAO();
    private static final HistoricoEntregaDAO historicoDAO = new HistoricoEntregaDAO();
    private static final RelatorioDAO relatorioDAO = new RelatorioDAO();

    public static void main(String[] args) {
        boolean rodando = true;

        while (rodando) {
            exibirMenu();
            try {
                int op = SC.nextInt();
                SC.nextLine(); // Limpa o buffer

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
                        System.out.println("Saindo do sistema logístico...");
                        rodando = false;
                    }
                    default -> System.out.println("⚠️ Opção inválida! Escolha um número de 0 a 16.");
                }
            } catch (InputMismatchException e) {
                System.out.println("❌ Erro: Digite apenas números inteiros para o menu.");
                SC.nextLine(); // Limpa token incorreto
            } catch (Exception e) {
                System.out.println("❌ Erro inesperado na operação: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    private static void exibirMenu() {
        System.out.println("\n=== MENU LOGÍSTICA - DESAFIO MASTER ===");
        System.out.println("1 - Cadastrar Cliente            2 - Cadastrar Motorista");
        System.out.println("3 - Criar Pedido                 4 - Atribuir Pedido a Motorista (Gerar Entrega)");
        System.out.println("5 - Registrar Evento (Histórico) 6 - Atualizar Status da Entrega");
        System.out.println("7 - Listar Todas as Entregas     8 - Relatório: Entregas por Motorista");
        System.out.println("9 - Relatório: Volume por Cliente 10 - Relatório: Pedidos Pendentes por Estado");
        System.out.println("11 - Relatório: Atrasos por Cidade 12 - Buscar Pedido por CPF/CNPJ");
        System.out.println("13 - Cancelar Pedido             14 - Excluir Entrega");
        System.out.println("15 - Excluir Cliente             16 - Excluir Motorista");
        System.out.println("0 - Sair");
        System.out.print("Selecione a opção: ");
    }

    private static void cadastrarCliente() throws SQLException {
        System.out.print("Nome: "); String nome = SC.nextLine();
        System.out.print("CPF/CNPJ: "); String doc = SC.nextLine();
        System.out.print("Endereço: "); String end = SC.nextLine();
        System.out.print("Cidade: "); String cid = SC.nextLine();
        System.out.print("Estado (UF): "); String est = SC.nextLine();

        Cliente c = new Cliente(nome, doc, end, cid, est);
        clienteDAO.salvar(c);
        System.out.println("✅ Cliente cadastrado!");
    }

    private static void cadastrarMotorista() throws SQLException {
        System.out.print("Nome: "); String nome = SC.nextLine();
        System.out.print("CNH: "); String cnh = SC.nextLine();
        System.out.print("Veículo: "); String veic = SC.nextLine();
        System.out.print("Cidade Base: "); String cid = SC.nextLine();

        Motorista m = new Motorista(nome, cnh, veic, cid);
        motoristaDAO.salvar(m);
        System.out.println("✅ Motorista cadastrado!");
    }

    private static void criarPedido() throws SQLException {
        System.out.print("ID do Cliente: "); int cliId = SC.nextInt();
        System.out.print("Volume (m³): "); double vol = SC.nextDouble();
        System.out.print("Peso (kg): "); double peso = SC.nextDouble();
        SC.nextLine(); 

        Pedido p = new Pedido(cliId, LocalDateTime.now(), vol, peso, "PENDENTE");
        pedidoDAO.salvar(p);
        System.out.println("✅ Pedido criado com status PENDENTE!");
    }

    private static void atribuirPedido() throws SQLException {
        System.out.print("ID do Pedido: "); int pedId = SC.nextInt();
        System.out.print("ID do Motorista: "); int motId = SC.nextInt();
        SC.nextLine();

        Entrega e = new Entrega(pedId, motId, LocalDateTime.now(), null, "EM_ROTA");
        entregaDAO.salvar(e);
        System.out.println("✅ Entrega Iniciada! Status: EM_ROTA.");
    }

    private static void registrarEvento() throws SQLException {
        System.out.print("ID da Entrega: "); int entId = SC.nextInt();
        SC.nextLine();
        System.out.print("Descrição do Evento: "); String desc = SC.nextLine();

        HistoricoEntrega h = new HistoricoEntrega(entId, LocalDateTime.now(), desc);
        historicoDAO.salvar(h);
        System.out.println("✅ Evento adicionado ao histórico.");
    }

    private static void atualizarStatusEntrega() throws SQLException {
        System.out.print("ID da Entrega: "); int entId = SC.nextInt();
        SC.nextLine();
        System.out.print("Novo Status (EM_ROTA, ENTREGUE, ATRASADA): "); String status = SC.nextLine().toUpperCase();

        Timestamp dataEntrega = null;
        if ("ENTREGUE".equals(status)) {
            dataEntrega = Timestamp.valueOf(LocalDateTime.now());
            
            // Regra cascata: Se entregou a entrega, atualiza o status do pedido associado
            int pedId = entregaDAO.buscarPedidoIdPorEntrega(entId);
            if (pedId != -1) {
                pedidoDAO.atualizarStatus(pedId, "ENTREGUE");
            }
        }
        
        entregaDAO.atualizarStatus(entId, status, dataEntrega);
        System.out.println("✅ Status da entrega modificado!");
    }

    private static void listarTodasEntregas() throws SQLException {
        imprimirLista(relatorioDAO.listarEntregasComDetalhes(), "TODAS AS ENTREGAS REGISTRADAS");
    }

    private static void relatorioEntregasPorMotorista() throws SQLException {
        imprimirLista(relatorioDAO.totalEntregasPorMotorista(), "TOTAL DE ENTREGAS POR MOTORISTA");
    }

    private static void relatorioClientesVolume() throws SQLException {
        imprimirLista(relatorioDAO.clientesComMaiorVolume(), "CLIENTES COM MAIOR VOLUME ENTREGUE");
    }

    private static void relatorioPendentesPorEstado() throws SQLException {
        imprimirLista(relatorioDAO.pedidosPendentesPorEstado(), "PEDIDOS PENDENTES POR ESTADO (UF)");
    }

    private static void relatorioAtrasadasPorCidade() throws SQLException {
        imprimirLista(relatorioDAO.entregasAtrasadasPorCidade(), "ENTREGAS ATRASADAS POR CIDADE");
    }

    private static void buscarPedidoPorCpfCnpj() throws SQLException {
        System.out.print("Digite o CPF/CNPJ do Cliente: ");
        String doc = SC.nextLine();
        imprimirLista(pedidoDAO.buscarPorCpfCnpj(doc), "PEDIDOS LOCALIZADOS");
    }

    private static void cancelarPedido() throws SQLException {
        System.out.print("ID do Pedido para Cancelar: ");
        int id = SC.nextInt(); SC.nextLine();
        pedidoDAO.atualizarStatus(id, "CANCELADO");
        System.out.println("✅ Pedido alterado para CANCELADO.");
    }

    private static void excluirEntrega() throws SQLException {
        System.out.print("ID da Entrega para Excluir: ");
        int id = SC.nextInt(); SC.nextLine();
        entregaDAO.excluir(id);
        System.out.println("✅ Entrega excluída com sucesso.");
    }

    private static void excluirCliente() throws SQLException {
        System.out.print("ID do Cliente para Excluir: ");
        int id = SC.nextInt(); SC.nextLine();

        // Validação de Dependência utilizando o método criado por você
        if (clienteDAO.temPedidos(id)) {
            System.out.println("❌ Erro: Não é possível remover este cliente. Existem pedidos ativos vinculados.");
        } else {
            clienteDAO.excluir(id);
            System.out.println("✅ Cliente excluído do banco.");
        }
    }

    private static void excluirMotorista() throws SQLException {
        System.out.print("ID do Motorista para Excluir: ");
        int id = SC.nextInt(); SC.nextLine();

        // Validação de Dependência usando a regra de contagem
        if (motoristaDAO.temEntregas(id)) {
            System.out.println("❌ Erro: Não é possível remover o motorista. Ele possui entregas vinculadas.");
        } else {
            motoristaDAO.excluir(id);
            System.out.println("✅ Motorista removido do banco.");
        }
    }

    private static void imprimirLista(List<String> itens, String titulo) {
        System.out.println("\n--- " + titulo + " ---");
        if (itens.isEmpty()) {
            System.out.println("Nenhum dado encontrado para este critério.");
        } else {
            itens.forEach(System.out::println);
        }
        System.out.println("-".repeat(titulo.length() + 8));
    }
}package org.example;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import org.example.DAO.*;
import org.example.Model.*;

public class Main {

    private static final Scanner SC = new Scanner(System.in);
    
    // Instanciando os DAOs que serão consumidos diretamente
    private static final ClienteDAO clienteDAO = new ClienteDAO();
    private static final MotoristaDAO motoristaDAO = new MotoristaDAO();
    private static final PedidoDAO pedidoDAO = new PedidoDAO();
    private static final EntregaDAO entregaDAO = new EntregaDAO();
    private static final HistoricoEntregaDAO historicoDAO = new HistoricoEntregaDAO();
    private static final RelatorioDAO relatorioDAO = new RelatorioDAO();

    public static void main(String[] args) {
        boolean rodando = true;

        while (rodando) {
            exibirMenu();
            try {
                int op = SC.nextInt();
                SC.nextLine(); // Limpa o buffer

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
                        System.out.println("Saindo do sistema logístico...");
                        rodando = false;
                    }
                    default -> System.out.println("⚠️ Opção inválida! Escolha um número de 0 a 16.");
                }
            } catch (InputMismatchException e) {
                System.out.println("❌ Erro: Digite apenas números inteiros para o menu.");
                SC.nextLine(); // Limpa token incorreto
            } catch (Exception e) {
                System.out.println("❌ Erro inesperado na operação: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    private static void exibirMenu() {
        System.out.println("\n=== MENU LOGÍSTICA - DESAFIO MASTER ===");
        System.out.println("1 - Cadastrar Cliente            2 - Cadastrar Motorista");
        System.out.println("3 - Criar Pedido                 4 - Atribuir Pedido a Motorista (Gerar Entrega)");
        System.out.println("5 - Registrar Evento (Histórico) 6 - Atualizar Status da Entrega");
        System.out.println("7 - Listar Todas as Entregas     8 - Relatório: Entregas por Motorista");
        System.out.println("9 - Relatório: Volume por Cliente 10 - Relatório: Pedidos Pendentes por Estado");
        System.out.println("11 - Relatório: Atrasos por Cidade 12 - Buscar Pedido por CPF/CNPJ");
        System.out.println("13 - Cancelar Pedido             14 - Excluir Entrega");
        System.out.println("15 - Excluir Cliente             16 - Excluir Motorista");
        System.out.println("0 - Sair");
        System.out.print("Selecione a opção: ");
    }

    private static void cadastrarCliente() throws SQLException {
        System.out.print("Nome: "); String nome = SC.nextLine();
        System.out.print("CPF/CNPJ: "); String doc = SC.nextLine();
        System.out.print("Endereço: "); String end = SC.nextLine();
        System.out.print("Cidade: "); String cid = SC.nextLine();
        System.out.print("Estado (UF): "); String est = SC.nextLine();

        Cliente c = new Cliente(nome, doc, end, cid, est);
        clienteDAO.salvar(c);
        System.out.println("✅ Cliente cadastrado!");
    }

    private static void cadastrarMotorista() throws SQLException {
        System.out.print("Nome: "); String nome = SC.nextLine();
        System.out.print("CNH: "); String cnh = SC.nextLine();
        System.out.print("Veículo: "); String veic = SC.nextLine();
        System.out.print("Cidade Base: "); String cid = SC.nextLine();

        Motorista m = new Motorista(nome, cnh, veic, cid);
        motoristaDAO.salvar(m);
        System.out.println("✅ Motorista cadastrado!");
    }

    private static void criarPedido() throws SQLException {
        System.out.print("ID do Cliente: "); int cliId = SC.nextInt();
        System.out.print("Volume (m³): "); double vol = SC.nextDouble();
        System.out.print("Peso (kg): "); double peso = SC.nextDouble();
        SC.nextLine(); 

        Pedido p = new Pedido(cliId, LocalDateTime.now(), vol, peso, "PENDENTE");
        pedidoDAO.salvar(p);
        System.out.println("✅ Pedido criado com status PENDENTE!");
    }

    private static void atribuirPedido() throws SQLException {
        System.out.print("ID do Pedido: "); int pedId = SC.nextInt();
        System.out.print("ID do Motorista: "); int motId = SC.nextInt();
        SC.nextLine();

        Entrega e = new Entrega(pedId, motId, LocalDateTime.now(), null, "EM_ROTA");
        entregaDAO.salvar(e);
        System.out.println("✅ Entrega Iniciada! Status: EM_ROTA.");
    }

    private static void registrarEvento() throws SQLException {
        System.out.print("ID da Entrega: "); int entId = SC.nextInt();
        SC.nextLine();
        System.out.print("Descrição do Evento: "); String desc = SC.nextLine();

        HistoricoEntrega h = new HistoricoEntrega(entId, LocalDateTime.now(), desc);
        historicoDAO.salvar(h);
        System.out.println("✅ Evento adicionado ao histórico.");
    }

    private static void atualizarStatusEntrega() throws SQLException {
        System.out.print("ID da Entrega: "); int entId = SC.nextInt();
        SC.nextLine();
        System.out.print("Novo Status (EM_ROTA, ENTREGUE, ATRASADA): "); String status = SC.nextLine().toUpperCase();

        Timestamp dataEntrega = null;
        if ("ENTREGUE".equals(status)) {
            dataEntrega = Timestamp.valueOf(LocalDateTime.now());
            
            // Regra cascata: Se entregou a entrega, atualiza o status do pedido associado
            int pedId = entregaDAO.buscarPedidoIdPorEntrega(entId);
            if (pedId != -1) {
                pedidoDAO.atualizarStatus(pedId, "ENTREGUE");
            }
        }
        
        entregaDAO.atualizarStatus(entId, status, dataEntrega);
        System.out.println("✅ Status da entrega modificado!");
    }

    private static void listarTodasEntregas() throws SQLException {
        imprimirLista(relatorioDAO.listarEntregasComDetalhes(), "TODAS AS ENTREGAS REGISTRADAS");
    }

    private static void relatorioEntregasPorMotorista() throws SQLException {
        imprimirLista(relatorioDAO.totalEntregasPorMotorista(), "TOTAL DE ENTREGAS POR MOTORISTA");
    }

    private static void relatorioClientesVolume() throws SQLException {
        imprimirLista(relatorioDAO.clientesComMaiorVolume(), "CLIENTES COM MAIOR VOLUME ENTREGUE");
    }

    private static void relatorioPendentesPorEstado() throws SQLException {
        imprimirLista(relatorioDAO.pedidosPendentesPorEstado(), "PEDIDOS PENDENTES POR ESTADO (UF)");
    }

    private static void relatorioAtrasadasPorCidade() throws SQLException {
        imprimirLista(relatorioDAO.entregasAtrasadasPorCidade(), "ENTREGAS ATRASADAS POR CIDADE");
    }

    private static void buscarPedidoPorCpfCnpj() throws SQLException {
        System.out.print("Digite o CPF/CNPJ do Cliente: ");
        String doc = SC.nextLine();
        imprimirLista(pedidoDAO.buscarPorCpfCnpj(doc), "PEDIDOS LOCALIZADOS");
    }

    private static void cancelarPedido() throws SQLException {
        System.out.print("ID do Pedido para Cancelar: ");
        int id = SC.nextInt(); SC.nextLine();
        pedidoDAO.atualizarStatus(id, "CANCELADO");
        System.out.println("✅ Pedido alterado para CANCELADO.");
    }

    private static void excluirEntrega() throws SQLException {
        System.out.print("ID da Entrega para Excluir: ");
        int id = SC.nextInt(); SC.nextLine();
        entregaDAO.excluir(id);
        System.out.println("✅ Entrega excluída com sucesso.");
    }

    private static void excluirCliente() throws SQLException {
        System.out.print("ID do Cliente para Excluir: ");
        int id = SC.nextInt(); SC.nextLine();

        // Validação de Dependência utilizando o método criado por você
        if (clienteDAO.temPedidos(id)) {
            System.out.println("❌ Erro: Não é possível remover este cliente. Existem pedidos ativos vinculados.");
        } else {
            clienteDAO.excluir(id);
            System.out.println("✅ Cliente excluído do banco.");
        }
    }

    private static void excluirMotorista() throws SQLException {
        System.out.print("ID do Motorista para Excluir: ");
        int id = SC.nextInt(); SC.nextLine();

        // Validação de Dependência usando a regra de contagem
        if (motoristaDAO.temEntregas(id)) {
            System.out.println("❌ Erro: Não é possível remover o motorista. Ele possui entregas vinculadas.");
        } else {
            motoristaDAO.excluir(id);
            System.out.println("✅ Motorista removido do banco.");
        }
    }

    private static void imprimirLista(List<String> itens, String titulo) {
        System.out.println("\n--- " + titulo + " ---");
        if (itens.isEmpty()) {
            System.out.println("Nenhum dado encontrado para este critério.");
        } else {
            itens.forEach(System.out::println);
        }
        System.out.println("-".repeat(titulo.length() + 8));
    }
}