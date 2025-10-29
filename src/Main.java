public class Main {
    public static void main(String[] args) {
        Alumno pepito = new Alumno("Pepito", "Perez Alvarez");
        Profesor p = new Profesor("Paloma", 2020);
        Curso c = new Curso("Java", 1, pepito, p);
        System.out.println(c);
    }
}