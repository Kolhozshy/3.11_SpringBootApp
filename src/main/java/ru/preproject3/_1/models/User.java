package ru.preproject3._1.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "Users")
public class User {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotEmpty(message = "Поле не должно быть пустым")
    @Size(min = 2, max = 30, message = "Имя должно содержать от 2 до 30 символов")
    @Pattern(regexp = "^[a-zA-Zа-яА-Я\\s\\-']+$", message = "Имя должно содержать только буквы")
    @Column(name = "name")
    private String name;

    @Min(value = 0, message = "Возраст дожен быть больше 0")
    @Max(value = 100, message = "Возраст должен быть меньше 100")
    @NotNull(message = "Введите свой возраст")
    @Column(name = "age")
    private int age;

    @NotEmpty(message = "Поле не может быть пустым")
    @Email(message = "Эл.почта введена некорректно")
    @Column(name = "email")
    private String email;

    public User() {

    }

    public User(String name, int age, String email) {
        this.name = name;
        this.age = age;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", email='" + email + '\'' +
                '}';
    }
}
