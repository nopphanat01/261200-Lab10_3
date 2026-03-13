public class DocumentFileHandler implements Handler {

    private Handler next;   // handler ตัวถัดไป
    private String name;

    public DocumentFileHandler(String name) {
        this.name = name;
    }

    public void setNext(Handler next) {
        this.next = next; // เชื่อม handler ถัดไป
    }

    public void process(File file) {
        if (file.getType().equals("document")) {
            System.out.println(name + " processed document file: " + file.getName());
        } else if (next != null) {
            next.process(file); // ส่งต่อถ้าไม่ใช่ประเภทนี้
        } else {
            System.out.println("No handler found for file: " + file.getName());
        }
    }
}