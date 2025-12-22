import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        // Создаем клиентов
        Client client1 = new Client("Иван", "Иванов", 1990);
        Client client2 = new Client("Мария", "Петрова", 1985);
        Client client3 = new Client("Алексей", "Сидоров", 1995);
        
        // Создаем абонементы
        Abonement abonement1 = new OrdinaryAbonement(client1, 3);
        Abonement abonement2 = new VIPAbonement(client2, 6);
        Abonement abonement3 = new OrdinaryAbonement(client3, 1);
        
        // Создаем фитнес-клуб
        FitnessClub fitnessClub = new FitnessClub();
        
        // Текущий час (для тестирования)
        int currentHour = LocalTime.now().getHour();
        System.out.println("Текущее время: " + currentHour + ":00");
        
        // Добавляем клиентов в зоны
        System.out.println("\n--- Попытка входа в зоны ---");
        fitnessClub.addToZone(abonement1, "gym", currentHour);
        fitnessClub.addToZone(abonement2, "gym", currentHour);
        fitnessClub.addToZone(abonement2, "pool", currentHour);
        fitnessClub.addToZone(abonement2, "group", currentHour);
        fitnessClub.addToZone(abonement3, "pool", currentHour); // Должно отказать
        
        // Показываем информацию
        fitnessClub.displayZoneInfo();
        
        // Меняем абонемент
        System.out.println("\n--- Смена абонемента ---");
        Abonement newAbonement = fitnessClub.changeAbonement(abonement1, "VIP", 6);
        
        // Пробуем войти с новым абонементом
        System.out.println("\n--- Вход с новым абонементом ---");
        fitnessClub.addToZone(newAbonement, "pool", currentHour);
        fitnessClub.addToZone(newAbonement, "group", currentHour);
        
        fitnessClub.displayZoneInfo();
        
        // Закрываем клуб
        System.out.println("\n--- Закрытие клуба ---");
        fitnessClub.closeClub();
        fitnessClub.displayZoneInfo();
    }
}