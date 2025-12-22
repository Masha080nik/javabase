public class OrdinaryAbonement extends Abonement {
    
    public OrdinaryAbonement(Client owner, int durationMonths) {
        super(owner, durationMonths, "Обычный");
    }

    @Override
    public boolean canAccessPool(int currentHour) {
        return false; // Нет доступа в бассейн
    }

    @Override
    public boolean canAccessGroup(int currentHour) {
        return false; // Нет доступа на групповые занятия
    }

    @Override
    public boolean canAccessGym(int currentHour) {
        return isValid() && currentHour >= 8 && currentHour <= 22;
    }
}