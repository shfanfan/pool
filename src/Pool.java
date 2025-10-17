public class Pool {
    // שדות של המחלקה
    private int id;
    private int maxSwimmers;
    private int currentSwimmers;
    private double length;

    // בונה של המחלקה
    public Pool(int id, int maxSwimmers, double length) {
        this.id = id;
        this.maxSwimmers = maxSwimmers;
        this.length = length;
        this.currentSwimmers = 0; // בעת יצירה, אין אף אחד בבריכה
    }

    // עדכון מספר האנשים הנוכחי בבריכה
    public void setCurrentSwimmers(int currentSwimmers) {
        this.currentSwimmers = currentSwimmers;
    }

    // הוספת אנשים לבריכה
    public void addSwimmers(int number) {
        this.currentSwimmers += number;
    }

    // הורדת אנשים מהבריכה
    public void removeSwimmers(int number) {
        this.currentSwimmers -= number;
    }

    // עדכון הכמות המקסימלית של אנשים בבריכה
    public void setMaxSwimmers(int maxSwimmers) {
        this.maxSwimmers = maxSwimmers;
    }

    // החזרת הכמות המקסימלית של אנשים בבריכה
    public int getMaxSwimmers() {
        return this.maxSwimmers;
    }

    // החזרת מספר האנשים הנוכחי בבריכה
    public int getCurrentSwimmers() {
        return this.currentSwimmers;
    }

    // החזרת מספר הסידורי של הבריכה
    public int getId() {
        return this.id;
    }

    // החזרת אורך הבריכה
    public double getLength() {
        return this.length;
    }

    // החזרת תיאור של הבריכה
    @Override
    public String toString() {
        return "Pool number " + id + "\n" +
               "Num Swimmers: " + maxSwimmers + "\n" +
               "Current Swimmers: " + currentSwimmers + "\n" +
               "Pool length: " + length;
    }
}