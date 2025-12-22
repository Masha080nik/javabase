public class FitnessClub {
    private static final int MAX_CAPACITY = 100;
    
    private Abonement[] gymAbonements = new Abonement[MAX_CAPACITY];
    private Abonement[] poolAbonements = new Abonement[MAX_CAPACITY];
    private Abonement[] groupAbonements = new Abonement[MAX_CAPACITY];
    
    private int gymCount = 0;
    private int poolCount = 0;
    private int groupCount = 0;

    // Добавление абонемента в зону
    public boolean addToZone(Abonement abonement, String zone, int currentHour) {
        if (currentHour < 6 || currentHour > 24) {
            System.out.println("Клуб закрыт! Часы работы: 6:00 - 24:00");
            return false;
        }

        if (!abonement.isValid()) {
            System.out.println("Абонемент просрочен!");
            return false;
        }

        switch (zone.toLowerCase()) {
            case "gym":
                if (!abonement.canAccessGym(currentHour)) {
                    System.out.println("Нет доступа в тренажерный зал в это время");
                    return false;
                }
                if (gymCount < MAX_CAPACITY && !isInZone(abonement, gymAbonements, gymCount)) {
                    gymAbonements[gymCount++] = abonement;
                    System.out.println("Клиент " + abonement.getOwner().getFirstName() + 
                                     " добавлен в тренажерный зал");
                    return true;
                }
                break;
                
            case "pool":
                if (!abonement.canAccessPool(currentHour)) {
                    System.out.println("Нет доступа в бассейн");
                    return false;
                }
                if (poolCount < MAX_CAPACITY && !isInZone(abonement, poolAbonements, poolCount)) {
                    poolAbonements[poolCount++] = abonement;
                    System.out.println("Клиент " + abonement.getOwner().getFirstName() + 
                                     " добавлен в бассейн");
                    return true;
                }
                break;
                
            case "group":
                if (!abonement.canAccessGroup(currentHour)) {
                    System.out.println("Нет доступа на групповые занятия");
                    return false;
                }
                if (groupCount < MAX_CAPACITY && !isInZone(abonement, groupAbonements, groupCount)) {
                    groupAbonements[groupCount++] = abonement;
                    System.out.println("Клиент " + abonement.getOwner().getFirstName() + 
                                     " добавлен на групповые занятия");
                    return true;
                }
                break;
        }
        
        System.out.println("Зона заполнена или клиент уже в этой зоне");
        return false;
    }

    // Проверка нахождения в зоне
    private boolean isInZone(Abonement abonement, Abonement[] zoneArray, int count) {
        for (int i = 0; i < count; i++) {
            if (zoneArray[i].getOwner().getId() == abonement.getOwner().getId()) {
                return true;
            }
        }
        return false;
    }

    // Закрытие клуба
    public void closeClub() {
        gymAbonements = new Abonement[MAX_CAPACITY];
        poolAbonements = new Abonement[MAX_CAPACITY];
        groupAbonements = new Abonement[MAX_CAPACITY];
        gymCount = 0;
        poolCount = 0;
        groupCount = 0;
        System.out.println("Клуб закрыт. Все клиенты покинули зал.");
    }

    // Смена абонемента
    public Abonement changeAbonement(Abonement oldAbonement, String newType, int durationMonths) {
        Client owner = oldAbonement.getOwner();
        removeFromAllZones(owner);
        
        Abonement newAbonement;
        if (newType.equalsIgnoreCase("vip")) {
            newAbonement = new VIPAbonement(owner, durationMonths);
        } else {
            newAbonement = new OrdinaryAbonement(owner, durationMonths);
        }
        
        System.out.println("Абонемент сменен для клиента " + owner.getFirstName() + 
                         ". Новый тип: " + newAbonement.getType());
        return newAbonement;
    }

    // Удаление из всех зон
    private void removeFromAllZones(Client client) {
        removeFromZone(client, gymAbonements, gymCount, "gym");
        removeFromZone(client, poolAbonements, poolCount, "pool");
        removeFromZone(client, groupAbonements, groupCount, "group");
    }

    private void removeFromZone(Client client, Abonement[] zoneArray, int count, String zoneName) {
        for (int i = 0; i < count; i++) {
            if (zoneArray[i].getOwner().getId() == client.getId()) {
                // Сдвигаем элементы
                for (int j = i; j < count - 1; j++) {
                    zoneArray[j] = zoneArray[j + 1];
                }
                zoneArray[count - 1] = null;
                System.out.println("Клиент " + client.getFirstName() + " удален из зоны: " + zoneName);
                break;
            }
        }
    }

    // Отображение информации по зонам
    public void displayZoneInfo() {
        System.out.println("\n=== ИНФОРМАЦИЯ ПО ЗОНАМ ===");
        System.out.println("Тренажерный зал (" + gymCount + " чел.):");
        for (int i = 0; i < gymCount; i++) {
            System.out.println("  " + gymAbonements[i].getOwner());
        }
        
        System.out.println("\nБассейн (" + poolCount + " чел.):");
        for (int i = 0; i < poolCount; i++) {
            System.out.println("  " + poolAbonements[i].getOwner());
        }
        
        System.out.println("\nГрупповые занятия (" + groupCount + " чел.):");
        for (int i = 0; i < groupCount; i++) {
            System.out.println("  " + groupAbonements[i].getOwner());
        }
    }
}