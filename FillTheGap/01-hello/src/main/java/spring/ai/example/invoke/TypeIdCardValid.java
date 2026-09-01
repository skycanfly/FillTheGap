package spring.ai.example.invoke;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// 1. 自定义注解
@Target({ElementType.TYPE}) // 注意：要标注在类上，因为需要跨字段
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = TypeIdCardValidator.class)
public @interface TypeIdCardValid {
    String message() default "类型为1时身份证必填";
    String conditionField() default "type";  // 新增：条件字段名
    String targetField() default "idCard";   // 新增：目标字段名
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
