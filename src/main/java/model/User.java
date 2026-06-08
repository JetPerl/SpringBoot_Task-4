package model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Schema(description = "Сущность пользователя системы")
public class User {

    @Schema(description = "Уникальный идентификатор пользователя", example = "3", accessMode = Schema.AccessMode.READ_ONLY)
    Long id;

    @Schema(description = "Имя пользователя", example = "James")
    String name;

    @Schema(description = "Фамилия пользователя", example = "Brown")
    String lastName;

    @Schema(description = "Возраст пользователя", example = "22")
    Byte age;

    @Override
    public String toString() {
        return "model.User{ " + "id =" + id + ", name = " + name + ", lastName = " + lastName + ", age = " + age + " }";
    }
}