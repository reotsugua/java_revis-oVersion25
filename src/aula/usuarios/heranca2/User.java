package aula.usuarios.heranca2;

import java.util.regex.Pattern;

public abstract class User {
    protected String name;
    protected String email;
    protected String password;
    final protected boolean administrator;

    public User(String name, String email, String password, boolean administrator) {
        setName(name);
        setEmail(email);
        setPassword(password);
        this.administrator = administrator;
    }

    public void logIn(){
        System.out.println("Realizando login...");
    }
    public void logOff(){
        System.out.println("Realizando logoff...");
    }
    public void changeData(String newName, String newEmail){
        if (newName.equals(this.name)) throw new IllegalArgumentException("Novo nome deve ser diferente do atual!");
        if (newEmail.equals(this.email)) throw new IllegalArgumentException("Novo email deve ser diferente do atual!");
        setEmail(newEmail);
        setName(newName);
    };
    public void changePassword(String newPassword){
        if (newPassword.equals(this.password)) throw new IllegalArgumentException("A senha deve ser diferente da atual!");
        setPassword(newPassword);
    };



    static boolean validateEmail(String email) {
        String regex = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";

        return Pattern.matches(regex, email);
    }

    private void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name Invalid!");
        this.name = name;
    }

    private void setEmail(String email) {
        if (!validateEmail(email)) throw new IllegalArgumentException("Email Invalid");
        this.email = email;
    }

    private void setPassword(String password) {
        if (password == null || password.isBlank()) throw new IllegalArgumentException("Password Invalid");
        this.password = password;
    }
}
