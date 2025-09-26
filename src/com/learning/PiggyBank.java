package com.learning;

/**
 * Class นี้จำลองการทำงานของกระปุกออมสิน
 * มีชื่อเจ้าของ (ownerName) และจำนวนเงิน (money)
 */
public class PiggyBank {

    // 1. Fields: ตัวแปรสำหรับเก็บข้อมูล
    String ownerName; // ชื่อเจ้าของกระปุก
    double money;     // จำนวนเงินในกระปุก

    /**
     * 2. Constructor: เมธอดพิเศษที่จะถูกเรียกเมื่อสร้าง Object ใหม่
     * @param ownerName คือชื่อของเจ้าของกระปุกที่เราจะสร้าง
     */
    public PiggyBank(String ownerName, double money) {
        this.ownerName = ownerName; // กำหนดค่า ownerName ตามที่รับเข้ามา
        this.money = 0.0;           // กระปุกใหม่ ให้เงินเริ่มต้นที่ 0 เสมอ
    }

    /**
     * 3. Methods: การกระทำที่ Object นี้สามารถทำได้
     */

    /**
     * เมธอดสำหรับเพิ่มเงิน (หยอดเงิน) เข้ากระปุก
     * @param amount คือจำนวนเงินที่ต้องการเพิ่ม
     */
    public void addMoney(double amount) {
        this.money = this.money + amount; // หรือใช้ this.money += amount;
        System.out.println("หยอดเงินใส่กระปุกของ " + this.ownerName + " จำนวน " + amount + " บาท");
    }

    /**
     * เมธอดสำหรับแสดงจำนวนเงินทั้งหมดในปัจจุบัน
     */
    public void showMoney() {
        System.out.println("กระปุกของ " + this.ownerName + " มีเงินทั้งหมด " + this.money + " บาท");
    }

    public static void main(String[] args) {
        PiggyBank porjai = new PiggyBank("น้องพอใจ", 0.0);

        porjai.showMoney();

        porjai.addMoney(300000.0);
        porjai.addMoney(20000.0);

        porjai.showMoney();
    }
}