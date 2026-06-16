import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        UserStory us1 = new UserStory(1, "Логін", 5);
        UserStory us2 = new UserStory(2, "Реєстрація", 3, us1);

        System.out.println("--- Тестування UserStory ---");
        System.out.println(us1);
        System.out.println(us2);

        us1.complete();
        System.out.println("Статус US1 після complete(): " + us1.isCompleted());

        Bug bug = Bug.createBug(3, "Кнопка не натискається", 2, us1);
        System.out.println("\n--- Тестування Bug ---");
        System.out.println(bug);

        Sprint sprint = new Sprint(10, 3);
        System.out.println("\n--- Тестування Sprint ---");
        System.out.println("Додавання незавершеної US2: " + sprint.addUserStory(us2));
        System.out.println("Додавання завершеної US1: " + sprint.addUserStory(us1));
        System.out.println("Додавання бага: " + sprint.addBug(bug));

        System.out.println("Сумарна оцінка часу: " + sprint.getTotalEstimate());
        System.out.println("Тікети у спринті: " + Arrays.toString(sprint.getTickets()));
    }
}