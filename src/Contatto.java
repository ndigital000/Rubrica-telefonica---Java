public class Contatto {
    String nome,cognome,email;
    int numero;

    // Costruttore
    public Contatto(String nome, String cognome, int numero){
        this.nome= nome;
        this.cognome= cognome;
        this.numero=numero;
        this.email=null; //inizialmente facoltativo
    }

    //  Metodi getter
    public String getNome(){
        return nome;

    }
    public String getCognome(){
        return cognome;

    }
    public String getEmail(){
        return email;

    }
    public int getNumero(){
        return numero;
    }

    // Metodi setter
    public void setNome(String nome){
        this.nome= nome;
    }
    public void setCognome(String cognome){
        this.cognome=cognome;
    }
    public void setEmail(String email){
        this.email=email;
    }
    public void setNumero(int numero){
        this.numero=numero;
    }


}
