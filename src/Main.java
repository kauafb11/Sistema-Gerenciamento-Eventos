import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static SistemaEventos sistema = new SistemaEventos();
    private static Scanner scanner = new Scanner(System.in);
    private static Usuario usuarioLogado = null;
    
    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("   SISTEMA DE GERENCIAMENTO DE EVENTOS");
        System.out.println("===========================================\n");
        
        inicializarDadosExemplo();
        
        while (true) {
            if (usuarioLogado == null) {
                menuLogin();
            } else {
                menuPrincipal();
            }
        }
    }
    
    private static void inicializarDadosExemplo() {
        // Criar usuários de exemplo
        Usuario user1 = new Usuario("João Silva", "Rua A, 123", "São Paulo");
        Usuario user2 = new Usuario("Maria Santos", "Av. B, 456", "São Paulo");
        Usuario user3 = new Usuario("Pedro Costa", "Rua C, 789", "Rio de Janeiro");
        
        sistema.cadastrarUsuario(user1);
        sistema.cadastrarUsuario(user2);
        sistema.cadastrarUsuario(user3);
        
        // Criar eventos de exemplo
        Evento evento1 = new Evento(
            "Festa de Ano Novo",
            "Clube ABC - Av. Principal, 1000",
            "Festa",
            LocalDateTime.of(2026, 12, 31, 22, 0),
            "Grande festa de réveillon com música ao vivo e queima de fogos"
        );
        
        Evento evento2 = new Evento(
            "Jogo de Futebol",
            "Estádio Municipal",
            "Evento Esportivo",
            LocalDateTime.of(2026, 2, 15, 16, 0),
            "Clássico local - Time A vs Time B"
        );
        
        Evento evento3 = new Evento(
            "Show de Rock",
            "Arena Central",
            "Show",
            LocalDateTime.of(2026, 3, 20, 21, 0),
            "Apresentação de bandas de rock nacionais"
        );
        
        Evento evento4 = new Evento(
            "Workshop de Java",
            "Centro de Tecnologia",
            "Workshop",
            LocalDateTime.now().plusDays(2),
            "Aprenda programação orientada a objetos com Java"
        );
        
        sistema.cadastrarEvento(evento1);
        sistema.cadastrarEvento(evento2);
        sistema.cadastrarEvento(evento3);
        sistema.cadastrarEvento(evento4);
        
        // Adicionar participantes
        sistema.participarEvento(user1, evento1);
        sistema.participarEvento(user2, evento1);
        sistema.participarEvento(user1, evento4);
        
        System.out.println("\n✓ Dados de exemplo carregados com sucesso!\n");
    }
    
    private static void menuLogin() {
        System.out.println("\n--- LOGIN ---");
        System.out.println("1. Fazer login");
        System.out.println("2. Cadastrar novo usuário");
        System.out.println("3. Sair");
        System.out.print("Escolha uma opção: ");
        
        int opcao = scanner.nextInt();
        scanner.nextLine();
        
        switch (opcao) {
            case 1:
                fazerLogin();
                break;
            case 2:
                cadastrarNovoUsuario();
                break;
            case 3:
                System.out.println("Saindo do sistema...");
                System.exit(0);
            default:
                System.out.println("Opção inválida!");
        }
    }
    
    private static void fazerLogin() {
        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();
        
        for (Usuario usuario : sistema.getUsuarios()) {
            if (usuario.getNome().equalsIgnoreCase(nome)) {
                usuarioLogado = usuario;
                System.out.println("\n✓ Login realizado com sucesso! Bem-vindo, " + nome + "!");
                return;
            }
        }
        
        System.out.println("✗ Usuário não encontrado!");
    }
    
    private static void cadastrarNovoUsuario() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Endereço: ");
        String endereco = scanner.nextLine();
        System.out.print("Cidade: ");
        String cidade = scanner.nextLine();
        
        Usuario novoUsuario = new Usuario(nome, endereco, cidade);
        sistema.cadastrarUsuario(novoUsuario);
        usuarioLogado = novoUsuario;
        System.out.println("\n✓ Usuário cadastrado e logado com sucesso!");
    }
    
    private static void menuPrincipal() {
        System.out.println("\n=== MENU PRINCIPAL ===");
        System.out.println("Usuário: " + usuarioLogado.getNome() + " | Cidade: " + usuarioLogado.getCidade());
        System.out.println("\n1. Listar todos os eventos");
        System.out.println("2. Listar eventos por categoria");
        System.out.println("3. Cadastrar novo evento");
        System.out.println("4. Participar de um evento");
        System.out.println("5. Cancelar participação em evento");
        System.out.println("6. Ver meus eventos");
        System.out.println("7. Ver eventos próximos (próximas 48h)");
        System.out.println("8. Ver eventos que já ocorreram");
        System.out.println("9. Salvar eventos em arquivo");
        System.out.println("10. Carregar eventos do arquivo");
        System.out.println("11. Gerenciar categorias");
        System.out.println("0. Logout");
        System.out.print("\nEscolha uma opção: ");
        
        int opcao = scanner.nextInt();
        scanner.nextLine();
        
        switch (opcao) {
            case 1:
                listarTodosEventos();
                break;
            case 2:
                listarEventosPorCategoria();
                break;
            case 3:
                cadastrarNovoEvento();
                break;
            case 4:
                participarDeEvento();
                break;
            case 5:
                cancelarParticipacao();
                break;
            case 6:
                verMeusEventos();
                break;
            case 7:
                verEventosProximos();
                break;
            case 8:
                verEventosPassados();
                break;
            case 9:
                sistema.salvarEventos();
                break;
            case 10:
                sistema.carregarEventos();
                break;
            case 11:
                gerenciarCategorias();
                break;
            case 0:
                usuarioLogado = null;
                System.out.println("Logout realizado com sucesso!");
                break;
            default:
                System.out.println("Opção inválida!");
        }
    }
    
    private static void listarTodosEventos() {
        List<Evento> eventos = sistema.listarEventos();
        System.out.println("\n=== TODOS OS EVENTOS ===");
        if (eventos.isEmpty()) {
            System.out.println("Nenhum evento cadastrado.");
        } else {
            for (int i = 0; i < eventos.size(); i++) {
                System.out.println("\n[" + (i + 1) + "]" + eventos.get(i));
            }
        }
    }
    
    private static void listarEventosPorCategoria() {
        System.out.println("\n=== CATEGORIAS DISPONÍVEIS ===");
        List<String> categorias = sistema.getCategorias();
        for (int i = 0; i < categorias.size(); i++) {
            System.out.println((i + 1) + ". " + categorias.get(i));
        }
        
        System.out.print("\nEscolha uma categoria: ");
        int escolha = scanner.nextInt();
        scanner.nextLine();
        
        if (escolha > 0 && escolha <= categorias.size()) {
            String categoria = categorias.get(escolha - 1);
            List<Evento> eventos = sistema.listarEventosPorCategoria(categoria);
            
            System.out.println("\n=== EVENTOS DA CATEGORIA: " + categoria + " ===");
            if (eventos.isEmpty()) {
                System.out.println("Nenhum evento encontrado nesta categoria.");
            } else {
                eventos.forEach(System.out::println);
            }
        } else {
            System.out.println("Categoria inválida!");
        }
    }
    
    private static void cadastrarNovoEvento() {
        System.out.println("\n=== CADASTRAR NOVO EVENTO ===");
        
        System.out.print("Nome do evento: ");
        String nome = scanner.nextLine();
        
        System.out.print("Endereço: ");
        String endereco = scanner.nextLine();
        
        System.out.println("\nCategorias disponíveis:");
        List<String> categorias = sistema.getCategorias();
        for (int i = 0; i < categorias.size(); i++) {
            System.out.println((i + 1) + ". " + categorias.get(i));
        }
        System.out.print("Escolha a categoria: ");
        int catEscolha = scanner.nextInt();
        scanner.nextLine();
        String categoria = categorias.get(catEscolha - 1);
        
        System.out.print("Dia (1-31): ");
        int dia = scanner.nextInt();
        System.out.print("Mês (1-12): ");
        int mes = scanner.nextInt();
        System.out.print("Ano: ");
        int ano = scanner.nextInt();
        System.out.print("Hora (0-23): ");
        int hora = scanner.nextInt();
        System.out.print("Minuto (0-59): ");
        int minuto = scanner.nextInt();
        scanner.nextLine();
        
        LocalDateTime horario = LocalDateTime.of(ano, mes, dia, hora, minuto);
        
        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();
        
        Evento novoEvento = new Evento(nome, endereco, categoria, horario, descricao);
        sistema.cadastrarEvento(novoEvento);
        System.out.println("\n✓ Evento cadastrado com sucesso!");
    }
    
    private static void participarDeEvento() {
        List<Evento> eventos = sistema.listarEventos();
        System.out.println("\n=== PARTICIPAR DE EVENTO ===");
        
        if (eventos.isEmpty()) {
            System.out.println("Nenhum evento disponível.");
            return;
        }
        
        for (int i = 0; i < eventos.size(); i++) {
            System.out.println("\n[" + (i + 1) + "]" + eventos.get(i));
        }
        
        System.out.print("\nEscolha o número do evento: ");
        int escolha = scanner.nextInt();
        scanner.nextLine();
        
        if (escolha > 0 && escolha <= eventos.size()) {
            Evento evento = eventos.get(escolha - 1);
            sistema.participarEvento(usuarioLogado, evento);
        } else {
            System.out.println("Evento inválido!");
        }
    }
    
    private static void cancelarParticipacao() {
        List<Evento> meusEventos = sistema.visualizarEventosDoUsuario(usuarioLogado);
        System.out.println("\n=== CANCELAR PARTICIPAÇÃO ===");
        
        if (meusEventos.isEmpty()) {
            System.out.println("Você não está participando de nenhum evento.");
            return;
        }
        
        for (int i = 0; i < meusEventos.size(); i++) {
            System.out.println("\n[" + (i + 1) + "]" + meusEventos.get(i));
        }
        
        System.out.print("\nEscolha o número do evento: ");
        int escolha = scanner.nextInt();
        scanner.nextLine();
        
        if (escolha > 0 && escolha <= meusEventos.size()) {
            Evento evento = meusEventos.get(escolha - 1);
            sistema.cancelarParticipacao(usuarioLogado, evento);
        } else {
            System.out.println("Evento inválido!");
        }
    }
    
    private static void verMeusEventos() {
        List<Evento> meusEventos = sistema.visualizarEventosDoUsuario(usuarioLogado);
        System.out.println("\n=== MEUS EVENTOS ===");
        
        if (meusEventos.isEmpty()) {
            System.out.println("Você não está participando de nenhum evento.");
        } else {
            meusEventos.forEach(System.out::println);
        }
    }
    
    private static void verEventosProximos() {
        List<Evento> eventosProximos = sistema.listarEventosProximos(48);
        System.out.println("\n=== EVENTOS PRÓXIMOS (48h) ===");
        
        if (eventosProximos.isEmpty()) {
            System.out.println("Nenhum evento nas próximas 48 horas.");
        } else {
            System.out.println("⚠ ATENÇÃO! Os seguintes eventos estão próximos:");
            eventosProximos.forEach(System.out::println);
        }
    }
    
    private static void verEventosPassados() {
        List<Evento> eventosPassados = sistema.listarEventosJaOcorridos();
        System.out.println("\n=== EVENTOS QUE JÁ OCORRERAM ===");
        
        if (eventosPassados.isEmpty()) {
            System.out.println("Nenhum evento passado registrado.");
        } else {
            eventosPassados.forEach(System.out::println);
        }
    }
    
    private static void gerenciarCategorias() {
        System.out.println("\n=== GERENCIAR CATEGORIAS ===");
        System.out.println("1. Ver categorias");
        System.out.println("2. Adicionar nova categoria");
        System.out.print("Escolha: ");
        
        int opcao = scanner.nextInt();
        scanner.nextLine();
        
        if (opcao == 1) {
            System.out.println("\nCategorias disponíveis:");
            sistema.getCategorias().forEach(c -> System.out.println("- " + c));
        } else if (opcao == 2) {
            System.out.print("Nome da nova categoria: ");
            String novaCategoria = scanner.nextLine();
            sistema.adicionarCategoria(novaCategoria);
        }
    }
}
