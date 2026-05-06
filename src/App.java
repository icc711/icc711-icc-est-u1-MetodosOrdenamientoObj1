import models.Person;

public class App {
    public static void main(String[] args) throws Exception {
        Person [] personas = {
            new Person("Juan", 20, new int[]{10, 15, 20}), // 15
            new Person("Maria", 18, new int[]{15, 20, 20}), // 17.5
            new Person("Pedro", 25, new int[]{20, 15, 20}), // 16.66 
            new Person("Ana", 22, new int[]{20, 20, 20}), // 20
            new Person("Jorge", 15, new int[]{10, 10, 20}), //
        };
        // Imprimir
        // Instanciamos
        // Ordenamos por edad
        // Volvemos a imprimir
        for (Person person : personas){
            System.out.println("--- Edades sin ordenar:");
            System.out.println(person);
        }
        controllers.PersonController pc = new controllers.PersonController();
        pc.sortPeopleByAge(personas);
        System.out.println("\n--- Orden por edad:");
        for (Person person : personas){
            System.out.println(person);
        }
        pc.sortPeopleByName(personas);
        System.out.println("\n--- Orden por nombre:");
        for (Person person : personas){
            System.out.println(person);
        }
        pc.sortPeopleByAvr(personas);
        System.out.println("\n--- Orden por promedio:");
        for (Person person : personas){
            System.out.println(person);
        }
    }
    public void sortPeopleByName(Person[] personas){
    }
}
