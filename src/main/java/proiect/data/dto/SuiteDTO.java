package proiect.data.dto;

public class SuiteDTO {
    private int id;
    private SuiteType type;
    private int size;
    private int price;

    public SuiteDTO(int id, SuiteType type, int size, int price) {
        this(type, size, price);
        this.id = id;
    }

    public SuiteDTO(int id) {
        this.id = id;
    }

    public SuiteDTO(SuiteType type, int size, int price) {
        this.type = type;
        this.size = size;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public SuiteType getType() {
        return type;
    }

    public int getSize() {
        return size;
    }

    public int getPrice() {
        return price;
    }
}
