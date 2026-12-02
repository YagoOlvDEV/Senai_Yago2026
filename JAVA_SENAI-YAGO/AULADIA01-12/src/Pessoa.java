public class Pessoa {
    //atributos
    private String nome;
    private int idade;
    private String email;
    
    

    //construtor
    //construtor 1 - todos os atributos
    public Pessoa(String nome, int idade, String email) {
        this.nome = nome;
        this.idade = idade;
        this.email = email;
    }

    // construtor 2 - apenas nome e idade
    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
        this.email = "não informado";
    }

    //construtor 3 - apenas nome
    public Pessoa(String nome) {
        this.nome = nome;
        this.idade = 0;
        this.email = "não informado";
    }
    
    
    
    public void exibir(){
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Email: " + email);
    }
    static void apresentar(){
    System.out.println("Boa noite,eu sou!"+nome);
 }
 static void apresentar(String nome){
   System.out.println(nome);

 }
 static void apresentar(String nome,int idade,String email){
   System.out.println("Olá, meu nome é " + nome + ", tenho " + idade + " anos e meu email é " + email);

 }
}
    
    
