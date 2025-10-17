public class App {
    public static void main(String[] args) throws Exception {
        
  // 1. יצירת בריכה 101
        Pool pool101 = new Pool(101, 20, 25.3);

        // 2. יצירת בריכה 102
        Pool pool102 = new Pool(102, 15, 30.4);

        // 3. עדכון מספר האנשים בבריכה 101 ל-10
        pool101.setCurrentSwimmers(10);

        // 4. הוספה של 4 אנשים לבריכה 102
        pool102.addSwimmers(4);

        // 5. הדפסת כמות כוללת של אנשים בבריכה 101 ו-102
        int totalSwimmers = pool101.getCurrentSwimmers() + pool102.getCurrentSwimmers();
        System.out.println("Total swimmers in pool 101 and 102: " + totalSwimmers);

        // 6. הדפסת המקומות הפנויים בכל בריכה
        int free101 = pool101.getMaxSwimmers() - pool101.getCurrentSwimmers();
        int free102 = pool102.getMaxSwimmers() - pool102.getCurrentSwimmers();
        System.out.println("Free spots in pool 101: " + free101);
        System.out.println("Free spots in pool 102: " + free102);

        // 7. הוצאה של 3 אנשים מבריכה 101
        pool101.removeSwimmers(3);

        // 8. יצירת בריכה 103 עם מקסימום המבקרים = סכום מקסימום ב-101 ו-102, אורך 5.5
        int max103 = pool101.getMaxSwimmers() + pool102.getMaxSwimmers();
        Pool pool103 = new Pool(103, max103, 5.5);

        // 9. עדכון מספר האנשים בבריכה 103 ל-20
        pool103.setCurrentSwimmers(20);

        // 10. הדפסת נתוני בריכה 103 באמצעות toString
        System.out.println("\nPool 103 details using toString:");
        System.out.println(pool103.toString());

        // 11. הדפסת נתוני בריכה 103 ללא שימוש ב-toString
        System.out.println("\nPool 103 details without using toString:");
        System.out.println("Pool number " + pool103.getId());
        System.out.println("Num Swimmers: " + pool103.getMaxSwimmers());
        System.out.println("Current Swimmers: " + pool103.getCurrentSwimmers());
        System.out.println("Pool length: " + pool103.getLength());

        // 12. הדפסת אורך מסלול שחייה עבור אדם ששחה 3 בריכות בבריכה 101
        double totalDistance = 3 * 2 * pool101.getLength(); // הלוך ושוב, פעמיים
        System.out.println("\nTotal swimming distance in pool 101 for 3 lengths (there and back): " + totalDistance + " meters");

        // 13. יצירת בריכה 104 עם אורך ממוצע של 101 ו-102, מקסימום 20 אנשים
        double avgLength = (pool101.getLength() + pool102.getLength()) / 2;
        Pool pool104 = new Pool(104, 20, avgLength);

        // הדפסת בריכה 104 לבדיקה
        System.out.println("\nPool 104 details:");
        System.out.println(pool104.toString());
    }
}
