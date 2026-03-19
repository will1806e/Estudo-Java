import java.math.BigDecimal;
import java.util.*;

public class banco {
    public static void main(String[] args) {
       int numero_conta = 1000;
       Contas lista_contas = new Contas(new ArrayList<Conta>());
       Scanner scanner = new Scanner(System.in);
        boolean running = true;
       while (running) {
        try {
            System.out.print("========= MENU =========\n" +
            "  1 - Criar nova conta\n" +
            "  2 - Depositar\n" +
            "  3 - Sacar\n" +
            "  4 - Ver saldo\n" +
            "  5 - Transferir\n" +
            "  6 - Listar contas\n" +
            "  0 - Sair\n" +
            "=======================\n" +
            "Escolha uma opção: ");
            int acao = scanner.nextInt();
            scanner.nextLine();

            switch (acao) {
                case 1:
                    System.out.print("\nDigite seu Nome: ");
                    String nome = scanner.nextLine();
                    while (true) {//Verifica se são apenas letras
                        if (nome.matches("[a-zA-ZÀ-ÿ ]+")) {
                            break;
                        } else {
                            System.out.print("\nDigite apenas letras!! Digite novamente: ");
                            nome = scanner.nextLine();
                        }
                    }
                    System.out.print("\nDigite seu CPF: ");
                    String cpf = scanner.nextLine();
                    while (true) { //Verifica se são apenas números ou em formato de  cpf
                        if (cpf.matches("\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}") || cpf.matches("\\d{11}")) {
                            if (cpf.matches("\\d{11}")) {
                                cpf = cpfFormatar(cpf);
                            }
                            break;
                        } else if (!cpf.matches("\\d{11}")) {
                            System.out.print("CPF inválido, caractéres insuficientes, Digite novamente: ");
                            cpf = scanner.nextLine();
                        } else {
                            System.out.print("Digite apenas números!! Digite novamente: ");
                            cpf = scanner.nextLine();
                        }
                    }
                    Cliente cliente = new Cliente(nome, cpf);
                    Conta conta = new Conta(numero_conta, cliente);
                    Boolean res = lista_contas.guardarConta(conta);
                    if (res) {
                        numero_conta += 1;
                    }
                    break;

                case 2:
                    if (lista_contas.tamanhoLista()) {
                        System.out.print("\nDigite o numero da conta: ");
                        int numero = scanner.nextInt();
                        scanner.nextLine();
                        Conta conta_select = lista_contas.selecionarConta(numero);
                        if (conta_select == null) {
                            break;
                        }
                        System.out.print("\nDigite o valor do Depósito: ");
                        BigDecimal valor = scanner.nextBigDecimal();
                        scanner.nextLine();
                        conta_select.depositar(valor);
                    }break;
                
                case 3:
                    if (lista_contas.tamanhoLista()) {
                        System.out.print("\nDigite o numero da conta: ");
                        int numero = scanner.nextInt();
                        scanner.nextLine();
                        Conta conta_select = lista_contas.selecionarConta(numero);
                        if (conta_select == null) {
                            break;
                        }
                        System.out.print("\nDigite o valor do Saque: ");
                        BigDecimal valor = scanner.nextBigDecimal();
                        scanner.nextLine();
                        conta_select.sacar(valor);
                    } break;
                
                case 4:
                    if (lista_contas.tamanhoLista()) {
                        System.out.print("\nDigite o numero da conta: ");
                        int numero = scanner.nextInt();
                        scanner.nextLine();
                        Conta conta_select = lista_contas.selecionarConta(numero);
                        System.out.println("\nA conta de número " + conta_select.getNumero() + " tem em seu saldo um valor de: " + conta_select.getSaldo());
                    }
                    break;

                case 5: 
                    if (lista_contas.getTamanho_lista() >= 2) {
                        System.out.print("\nDigite o número da conta de Origem: ");
                        int conta_origem = scanner.nextInt();
                        scanner.nextLine();
                        Conta conta_select1 = lista_contas.selecionarConta(conta_origem);
                        if (conta_select1 == null) {
                            break;
                        }
                        System.out.print("\nDigite o número da conta de Destino: ");
                        int conta_destino = scanner.nextInt();
                        scanner.nextLine();
                        Conta conta_select2 = lista_contas.selecionarConta(conta_destino);
                        if (conta_select2 == null) {
                            break;
                        }
                        System.out.print("\nDigite o valor a ser transferido: ");
                        BigDecimal valor = scanner.nextBigDecimal(); 
                        conta_select1.transferir(conta_select1, conta_select2, valor);
                    } else {
                        System.out.println("Contas insuficientes para realizar transação!!");
                    }
                    break;
                
                case 6:
                    if (lista_contas.tamanhoLista()) {
                        lista_contas.listarContas();
                    }
                    break;
                
                case 0:
                    System.out.println("\nPrograma Desligado com Sucesso!!");
                    running = false;
                    scanner.close();
                    break;
                default:
                    System.out.println("\nO valor digitado não corresponde a nenhuma acão!!");
            }
            } catch (NumberFormatException err){
                System.out.println("Valor não correspondente");
            }
            catch(Exception e){
                scanner.nextLine();
                System.out.println("Erro, digito incorreto!!");
                
            }
        }
    }

    public static String cpfFormatar(String cpf){
        return (cpf.substring(0, 3) + "." +
        cpf.substring(3, 6)) + "." +
        cpf.substring(6, 9) + "-" +
        cpf.substring(9, 11);
    }
}

class Cliente {
    //------------- Inicialização de Atributos e Método Construtor -------------
    String nome;
    String cpf;

    public Cliente(String nome, String cpf){
        this.nome = nome;
        this.cpf = cpf;
    }

    //------------- Funcões Geters -------------
    public String getNome() {
        return nome;
    }
    
    public String getCpf() {
        return cpf;
    }

    //------------- Métodos Da Conta -------------
    public String mostrarDados(){
        return ("Nome: " + this.nome + "\n" + 
        "CPF: " + this.cpf);
    }
}

class Conta{
    //------------- Inicialização de Atributos e Método Construtor -------------
    private int numero;
    private BigDecimal saldo = BigDecimal.valueOf(0, 2);
    private Cliente cliente;

    public Conta(int numero, Cliente cliente){
        this.numero = numero;
        this.cliente = Objects.requireNonNull(cliente);
    }

    //------------- Funcões Verificadoras -------------
    
    private boolean verificarValor(BigDecimal valor){
        if (valor == null) {
            System.out.println("O Valor Digitado foi nulo!");
            return (false);
        } else if (valor.compareTo(BigDecimal.ZERO) <= 0){
            System.out.println("O valor digitado tem que ser maior que 0!!");
            return (false);
        } else {
            return (true);
        }
    }

    //------------- Funcões Geters -------------
    public Cliente getCliente() {
        return cliente;
    }

    public int getNumero() {
        return numero;
    }

    //------------- Métodos Da Conta -------------
    void depositar(BigDecimal valor){
        if (verificarValor(valor)) {
            this.saldo = this.saldo.add(valor);
            System.out.println("Deposito Concluído!!");
        }
    }

    void sacar(BigDecimal valor){
        if (verificarValor(valor) && this.saldo.compareTo(valor) >= 0) {
          this.saldo = this.saldo.subtract(valor);
          System.out.println("Saque Concluído!!");
        } else if (this.saldo.compareTo(valor) <= 0){
            System.out.println("Você não tem o valor necessário na conta!");
        }
    }

    BigDecimal getSaldo(){
        return (this.saldo);
    }

    void transferir(Conta conta_origem, Conta conta_destino, BigDecimal valor){
        if (conta_origem.saldo.compareTo(valor) >= 0){
            conta_origem.saldo = conta_origem.saldo.subtract(valor);
            conta_destino.saldo = conta_destino.saldo.add(valor);
            System.out.println("Transferência completa!!");
        } else {
            System.out.println("Valor insuficiente na conta de origem!!");
            System.out.println("Transferência cancelada!");
        }
    }
}

class Contas {
    //------------- Inicialização de Atributos e Método Construtor -------------
    private ArrayList<Conta> lista_contas;
    
    public Contas(ArrayList<Conta> lista_contas){
        this.lista_contas = Objects.requireNonNull(lista_contas);
    }

    //------------- Métodos Da Lista de Contas -------------
    public int getTamanho_lista() {
        return lista_contas.size();
    }

    boolean verificarContas(Conta conta){
        if (this.lista_contas.isEmpty()) {
            return(true);
        }
        for (Conta conta2 : this.lista_contas) {
            if (conta2.getCliente().getCpf().equals(conta.getCliente().getCpf())) {
                System.out.println("Este CPF já está conectado á uma conta!");
                return(false);
            } else if(conta2.getNumero() ==  conta.getNumero()){
                System.out.println("Número da conta já existe!!");
                return(false);
            } else {return(true);}
        }
        return(false);
    }

    Conta selecionarConta(int numero_conta){
        for (Conta conta2 : lista_contas) {
            if (numero_conta == conta2.getNumero()) {
                return (conta2);
            }
        }
        System.out.println("Este número de conta não exite!");
        return(null);
    }

    Boolean guardarConta(Conta conta){
        if (verificarContas(conta)) {
            this.lista_contas.add(conta);
            System.out.println("Conta Armazenada com Sucesso!!");
            return (true);
        } else {
            System.out.println("Não foi possivel Armazenar a conta!");
            return (false);
        }
    }

    boolean tamanhoLista(){
            if (this.lista_contas.size() >= 1) {
            return(true);
            } else {
            System.out.println("Nenhuma conta foi criada!!");
            return(false);
            }
    }

    void listarContas(){
        System.out.println("========= Contas =========" + "\n");
        for (Conta conta : lista_contas) {
            System.out.println(conta.getCliente().mostrarDados() + "\n" +
                "Número da conta: " + conta.getNumero() + "\n \n");
        }
    }
}