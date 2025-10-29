public class CourierDelivery {
    public static void main(String[] args) {
        int totalFloors = 10;
        
        deliverPackages(totalFloors);
    }
    
    public static void deliverPackages(int totalFloors) {
        System.out.println("Курьер начинает доставку посылок в доме из " + totalFloors + " этажей");
        System.out.println("Распределение квартир: 1 этаж - 1-5, 2 этаж - 6-9, и т.д.");
        System.out.println();
        
        int apartmentNumber = 1;
        int totalPackages = 0;
        
        for (int floor = 1; floor <= totalFloors; floor++) {
            // Определяем количество квартир на текущем этаже
            int apartmentsOnFloor = (floor == 1) ? 5 : 4;
            
            System.out.println("=== Этаж " + floor + " (квартиры " + apartmentNumber + 
                             "-" + (apartmentNumber + apartmentsOnFloor - 1) + ") ===");
            
            for (int i = 0; i < apartmentsOnFloor; i++) {
                System.out.println("Доставка посылки в квартиру №" + apartmentNumber);
                apartmentNumber++;
                totalPackages++;
            }
            System.out.println();
        }
        
        System.out.println("Все посылки доставлены! Всего квартир: 41" + totalPackages);
    }
}