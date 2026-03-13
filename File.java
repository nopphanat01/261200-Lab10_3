public class File {
    private String name;
    private String type;
    private String path;

    public File(String name, String type, String path) {
        this.name = name;
        this.type = type;
        this.path = path;
    }

    public String getName() {
        return name; // คืนชื่อไฟล์
    }

    public String getType() {
        return type; // คืนประเภทไฟล์
    }

    public String getPath() {
        return path; // คืน path ของไฟล์
    }
}