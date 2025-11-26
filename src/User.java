//Criando a classes User:
public class User{
    private int id;
    private String nome;
    private String email;
    private String senha;


    //Criando o método:
    public User(int id, String nome, String email, String senha){
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senha = senha;



    }
    public int getId(){ return id;}
    public String getNome(){ return nome;}
    public String getEmail(){ return email;}
    public String getSenha(){ return senha;}

    public void setNome(String nome){ this.nome = nome;}
    public void setEmail(String email){ this.nome = email;}
    public void setSenha(String senha){ this.senha = senha;}

    @Override
    public String toString(){
        return  id +";"+nome+";"+email+";"+senha;
    }
    public static User fromString(String line){
        String[] p = line.split(";");
        return  new User(
                Integer.parseInt(p[0]),
                p[1],
                p[2],
                p[3]
        );
    }


}