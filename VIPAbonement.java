public class VIPAbonement extends Abonement {
    
    public VIPAbonement(Client owner, int durationMonths) {
        super(owner, durationMonths, "VIP");
    }

    @Override
    public boolean canAccessPool(int currentHour) {
        return isValid() && currentHour >= 6 && currentHour <= 24;
    }

    @Override
    public boolean canAccessGroup(int currentHour) {
        return isValid() && currentHour >= 6 && currentHour <= 24;
    }

    @Override
    public boolean canAccessGym(int currentHour) {
        return isValid() && currentHour >= 6 && currentHour <= 24;
    }
}