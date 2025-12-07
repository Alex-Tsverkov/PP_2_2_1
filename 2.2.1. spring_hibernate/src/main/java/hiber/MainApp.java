package hiber;

import hiber.config.AppConfig;
import hiber.model.Car;
import hiber.model.User;
import hiber.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.sql.SQLException;
import java.util.List;

public class MainApp {
    public static void main(String[] args) throws SQLException {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        UserService userService = context.getBean(UserService.class);
        userService.clearTables();

        Car car1 = new Car("Toyota Mark", 1998);
        Car car2 = new Car("Nissan GTR", 2007);
        Car car3 = new Car("Mitsubishi Evo", 2010);
        Car car4 = new Car("Subaru WRX", 2020);

        User user1 = new User("User1", "Lastname1", "user1@mail.ru");
        user1.setCar(car1);
        userService.add(user1);

        User user2 = new User("User2", "Lastname2", "user2@mail.ru");
        user2.setCar(car2);
        userService.add(user2);

        User user3 = new User("User3", "Lastname3", "user3@mail.ru");
        user3.setCar(car3);
        userService.add(user3);

        User user4 = new User("User4", "Lastname4", "user4@mail.ru");
        user4.setCar(car4);
        userService.add(user4);


        List<User> users = userService.listUsers();
        for (User user : users) {
            System.out.println("Id = " + user.getId());
            System.out.println("First Name = " + user.getFirstName());
            System.out.println("Last Name = " + user.getLastName());
            System.out.println("Email = " + user.getEmail());
            if (user.getCar() != null) {
                System.out.println("Car:" + user.getCar().getModel() + " Series:" + user.getCar().getSeries());
            }
            System.out.println();
        }
        System.out.println("___ Testing getUserByCar metod ___");
        String testModel = "Subaru WRX";
        int testSeries = 2020;

        User owner = userService.getUserByCar(testModel, testSeries);

        if (owner != null) {
            System.out.printf("The owner of the car '%s' series %d is: %s %s\n",
                    testModel, testSeries, owner.getFirstName(), owner.getLastName());
        } else {
            System.out.println("Owner not found for specified car details.");
        }

        context.close();
    }
}
