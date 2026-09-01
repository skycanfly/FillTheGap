package spring.ai.example.invoke;


import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.lang.reflect.Field;

public class TypeIdCardValidator implements ConstraintValidator<TypeIdCardValid, Object> {

    private String conditionField;
    private String targetField;
    @Override
    public void initialize(TypeIdCardValid constraintAnnotation) {
        // ⭐ 就在这里！把注解上配置的字段名取出来存好
        this.conditionField = constraintAnnotation.conditionField();
        this.targetField = constraintAnnotation.targetField();

    }

    // 2. 校验器实现（这里必须用反射）
    @Override
    public boolean isValid(Object object, ConstraintValidatorContext context) {
        try {
            // 反射获取 type 字段
            Field typeField = object.getClass().getDeclaredField("type");
            typeField.setAccessible(true);
            Integer type = (Integer) typeField.get(object);

            // 反射获取 idCard 字段
            Field idCardField = object.getClass().getDeclaredField("idCard");
            idCardField.setAccessible(true);
            String idCard = (String) idCardField.get(object);

            // 业务规则：type=1 时 idCard 不能为空
            if (type != null && type == 1) {
                return idCard != null && !idCard.isEmpty();
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}