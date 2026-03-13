public class TextFileHandler implements Handler {

    private Handler next;     // handler ตัวถัดไป
    private String name;      // ชื่อ handler

    public TextFileHandler(String name) {
        this.name = name;
    }

    public void setNext(Handler next) {
        this.next = next; // ตั้ง handler ถัดไป
    }

    public void process(File file) {
        if (file.getType().equals("text")) {
            System.out.println(name + " processed text file: " + file.getName());
        } else if (next != null) {
            next.process(file); // ส่งต่อให้ handler ถัดไป
        } else {
            System.out.println("No handler found for file: " + file.getName());
        }
    }
}