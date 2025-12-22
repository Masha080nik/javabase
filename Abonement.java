import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public abstract class Abonement {
    protected final LocalDate registrationDate;
    protected final LocalDate expiryDate;
    protected final Client owner;
    protected final String type;

    public Abonement(Client owner, int durationMonths, String type) {
        this.owner = owner;
        this.registrationDate = LocalDate.now();
        this.expiryDate = registrationDate.plusMonths(durationMonths);
        this.type = type;
    }

    public Client getOwner() {
        return owner;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public String getType() {
        return type;
    }

    public boolean isValid() {
        return LocalDate.now().isBefore(expiryDate) || LocalDate.now().isEqual(expiryDate);
    }

    public boolean canAccessGym(int currentHour) {
        return isValid() && currentHour >= 8 && currentHour <= 22;
    }

    public abstract boolean canAccessPool(int currentHour);
    public abstract boolean canAccessGroup(int currentHour);

    @Override
    public String toString() {
        return "јбонемент: " + type + 
               ", владелец: " + owner.getFirstName() + " " + owner.getLastName() +
               ", регистраци€: " + registrationDate + 
               ", окончание: " + expiryDate;
    }
}