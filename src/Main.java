import java.sql.SQLException;
import java.util.Scanner;
import java.util.List;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static ClienteDAO clienteDAO = new ClienteDAO();
    static AnimalDAO animalDAO = new AnimalDAO();
    static MedicoDAO medicoDAO = new MedicoDAO();
    
    public static void main(String[] args) {
        boolean continuar = true;
        
        while (continuar) {
            System.out.println("\n========== CLÍNICA VETERINÁRIA ==========");
            System.out.println("1. Gerenciar Clientes");
            System.out.println("2. Gerenciar Animais");
            System.out.println("3. Gerenciar Médicos");

            
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            
            int opcao = scanner.nextInt();
            scanner.nextLine();
            
            switch (opcao) {
                case 1:
                    menuClientes();
                    break;
                case 2:
                    menuAnimais();
                    break;
                case 3:
                    menuMedicos();
                    break;
                case 0:
                    continuar = false;
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
        scanner.close();
    }
    
    static void menuClientes() {
        boolean voltar = false;
        
        while (!voltar) {
            System.out.println("\n--- CLIENTES ---");
            System.out.println("1. Cadastrar Cliente");
            System.out.println("2. Listar Clientes");
            System.out.println("3. Buscar Cliente");
            System.out.println("4. Atualizar Cliente");
            System.out.println("5. Deletar Cliente");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");
            
            int opcao = scanner.nextInt();
            scanner.nextLine();
            
            try {
                switch (opcao) {
                    case 1:
                        cadastrarCliente();
                        break;
                    case 2:
                        listarClientes();
                        break;
                    case 3:
                        buscarCliente();
                        break;
                    case 4:
                        atualizarCliente();
                        break;
                    case 5:
                        deletarCliente();
                        break;
                    case 0:
                        voltar = true;
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }
            } catch (SQLException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }
    
    static void menuAnimais() {
        boolean voltar = false;
        
        while (!voltar) {
            System.out.println("\n--- ANIMAIS ---");
            System.out.println("1. Cadastrar Animal");
            System.out.println("2. Listar Animais");
            System.out.println("3. Buscar Animal");
            System.out.println("4. Atualizar Animal");
            System.out.println("5. Deletar Animal");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");
            
            int opcao = scanner.nextInt();
            scanner.nextLine();
            
            try {
                switch (opcao) {
                    case 1:
                        cadastrarAnimal();
                        break;
                    case 2:
                        listarAnimais();
                        break;
                    case 3:
                        buscarAnimal();
                        break;
                    case 4:
                        atualizarAnimal();
                        break;
                    case 5:
                        deletarAnimal();
                        break;
                    case 0:
                        voltar = true;
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }
            } catch (SQLException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }
    
    static void menuMedicos() {
        boolean voltar = false;
        
        while (!voltar) {
            System.out.println("\n--- MÉDICOS ---");
            System.out.println("1. Cadastrar Médico");
            System.out.println("2. Listar Médicos");
            System.out.println("3. Buscar Médico");
            System.out.println("4. Atualizar Médico");
            System.out.println("5. Deletar Médico");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");
            
            int opcao = scanner.nextInt();
            scanner.nextLine();
            
            try {
                switch (opcao) {
                    case 1:
                        cadastrarMedico();
                        break;
                    case 2:
                        listarMedicos();
                        break;
                    case 3:
                        buscarMedico();
                        break;
                    case 4:
                        atualizarMedico();
                        break;
                    case 5:
                        deletarMedico();
                        break;
                    case 0:
                        voltar = true;
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }
            } catch (SQLException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }
    
    // ===== OPERAÇÕES CLIENTE =====
    static void cadastrarCliente() throws SQLException {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Idade: ");
        int idade = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Número: ");
        String numero = scanner.nextLine();
        System.out.print("Endereço: ");
        String endereco = scanner.nextLine();
        
        Cliente cliente = new Cliente(nome, idade, numero, endereco);
        clienteDAO.cadastrarCliente(cliente);
    }
    
    static void listarClientes() throws SQLException {
        List<Cliente> clientes = clienteDAO.listarClientes();
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente encontrado!");
        } else {
            for (Cliente c : clientes) {
                System.out.println("\nID: " + c.getId() + " | Nome: " + c.getNome() + 
                                   " | Idade: " + c.getIdade() + " | Tel: " + c.getNumero());
            }
        }
    }
    
    static void buscarCliente() throws SQLException {
        System.out.print("ID do cliente: ");
        int id = scanner.nextInt();
        
        Cliente cliente = clienteDAO.buscarClienteId(id);
        if (cliente != null) {
            System.out.println("\nID: " + cliente.getId() + "\nNome: " + cliente.getNome() + 
                               "\nIdade: " + cliente.getIdade() + "\nTelefone: " + cliente.getNumero() +
                               "\nEndereço: " + cliente.getEndereco());
        } else {
            System.out.println("Cliente não encontrado!");
        }
    }
    
    static void atualizarCliente() throws SQLException {
        System.out.print("ID do cliente: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        
        Cliente cliente = clienteDAO.buscarClienteId(id);
        if (cliente != null) {
            System.out.print("Novo nome: ");
            cliente.setNome(scanner.nextLine());
            System.out.print("Nova idade: ");
            cliente.setIdade(scanner.nextInt());
            scanner.nextLine();
            System.out.print("Novo telefone: ");
            cliente.setNumero(scanner.nextLine());
            System.out.print("Novo endereço: ");
            cliente.setEndereco(scanner.nextLine());
            
            clienteDAO.atualizarCliente(cliente);
        } else {
            System.out.println("Cliente não encontrado!");
        }
    }
    
    static void deletarCliente() throws SQLException {
        System.out.print("ID do cliente: ");
        int id = scanner.nextInt();
        clienteDAO.deletarCliente(id);
    }
    
    // ===== OPERAÇÕES ANIMAL =====
    static void cadastrarAnimal() throws SQLException {
        System.out.print("Espécie: ");
        String especie = scanner.nextLine();
        System.out.print("Idade: ");
        int idade = scanner.nextInt();
        System.out.print("Peso: ");
        float peso = scanner.nextFloat();
        scanner.nextLine();
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("ID do Cliente: ");
        int clienteId = scanner.nextInt();
        
        Animal animal = new Animal(especie, idade, peso, nome, clienteId);
        animalDAO.cadastrarAnimal(animal);
    }
    
    static void listarAnimais() throws SQLException {
        List<Animal> animais = animalDAO.listarAnimais();
        if (animais.isEmpty()) {
            System.out.println("Nenhum animal encontrado!");
        } else {
            for (Animal a : animais) {
                System.out.println("\nID: " + a.getId() + " | Nome: " + a.getNome() + 
                                   " | Espécie: " + a.getEspecie() + " | Cliente ID: " + a.getClienteId());
            }
        }
    }
    
    static void buscarAnimal() throws SQLException {
        System.out.print("ID do animal: ");
        int id = scanner.nextInt();
        
        Animal animal = animalDAO.buscarAnimalId(id);
        if (animal != null) {
            System.out.println("\nID: " + animal.getId() + "\nNome: " + animal.getNome() + 
                               "\nEspécie: " + animal.getEspecie() + "\nIdade: " + animal.getIdade() +
                               "\nPeso: " + animal.getPeso() + " kg\nCliente ID: " + animal.getClienteId());
        } else {
            System.out.println("Animal não encontrado!");
        }
    }
    
    static void atualizarAnimal() throws SQLException {
        System.out.print("ID do animal: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        
        Animal animal = animalDAO.buscarAnimalId(id);
        if (animal != null) {
            System.out.print("Nova espécie: ");
            animal.setEspecie(scanner.nextLine());
            System.out.print("Nova idade: ");
            animal.setIdade(scanner.nextInt());
            System.out.print("Novo peso: ");
            animal.setPeso(scanner.nextFloat());
            scanner.nextLine();
            System.out.print("Novo nome: ");
            animal.setNome(scanner.nextLine());
            
            animalDAO.atualizarAnimal(animal);
        } else {
            System.out.println("Animal não encontrado!");
        }
    }
    
    static void deletarAnimal() throws SQLException {
        System.out.print("ID do animal: ");
        int id = scanner.nextInt();
        animalDAO.deletarAnimal(id);
    }
    
    // ===== OPERAÇÕES MÉDICO =====
    static void cadastrarMedico() throws SQLException {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Idade: ");
        int idade = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Tipo de Atendimento: ");
        String tipo = scanner.nextLine();
        
        MedicoVeterinario medico = new MedicoVeterinario(nome, idade, tipo);
        medicoDAO.cadastrarMedico(medico);
    }
    
    static void listarMedicos() throws SQLException {
        List<MedicoVeterinario> medicos = medicoDAO.listarMedicos();
        if (medicos.isEmpty()) {
            System.out.println("Nenhum médico encontrado!");
        } else {
            for (MedicoVeterinario m : medicos) {
                System.out.println("\nID: " + m.getId() + " | Nome: " + m.getNome() + 
                                   " | Idade: " + m.getIdade() + " | Atendimento: " + m.getTipoAtendimento());
            }
        }
    }
    
    static void buscarMedico() throws SQLException {
        System.out.print("ID do médico: ");
        int id = scanner.nextInt();
        
        MedicoVeterinario medico = medicoDAO.buscarMedicoId(id);
        if (medico != null) {
            System.out.println("\nID: " + medico.getId() + "\nNome: " + medico.getNome() + 
                               "\nIdade: " + medico.getIdade() + "\nTipo de Atendimento: " + medico.getTipoAtendimento());
        } else {
            System.out.println("Médico não encontrado!");
        }
    }
    
    static void atualizarMedico() throws SQLException {
        System.out.print("ID do médico: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        
        MedicoVeterinario medico = medicoDAO.buscarMedicoId(id);
        if (medico != null) {
            System.out.print("Novo nome: ");
            medico.setNome(scanner.nextLine());
            System.out.print("Nova idade: ");
            medico.setIdade(scanner.nextInt());
            scanner.nextLine();
            System.out.print("Novo tipo de atendimento: ");
            medico.setTipoAtendimento(scanner.nextLine());
            
            medicoDAO.atualizarMedico(medico);
        } else {
            System.out.println("Médico não encontrado!");
        }
    }
    
    static void deletarMedico() throws SQLException {
        System.out.print("ID do médico: ");
        int id = scanner.nextInt();
        medicoDAO.deletarMedico(id);
    }
}