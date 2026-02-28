package teme.w12_jdbc.ex2_pet_shop;

import java.util.Date;

public class PetDTO {

    private int id;
    private int typeId;
    private String name;
    private Date birthDate;
    private Gender gender;
    private int personId;

    public PetDTO(int id, int typeId, String name, Date birthDate, Gender gender, int personId) {
        this.id = id;
        this.typeId = typeId;
        this.name = name;
        this.birthDate = birthDate;
        this.gender = gender;
        this.personId = personId;
    }

    public int getId() {
        return id;
    }

    public int getTypeId() {
        return typeId;
    }

    public String getName() {
        return name;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public Gender getGender() {
        return gender;
    }

    public int getPersonId() {
        return personId;
    }

    @Override
    public String toString() {
        return "PetDTO{" +
                "id=" + id +
                ", typeId=" + typeId +
                ", name='" + name + '\'' +
                ", birthDate=" + birthDate +
                ", gender=" + gender +
                ", personId=" + personId +
                '}';
    }
}
