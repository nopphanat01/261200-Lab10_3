public interface Handler {
    void setNext(Handler next);   // กำหนด handler ถัดไปใน chain
    void process(File file);      // method สำหรับจัดการไฟล์
}