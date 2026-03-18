package bll;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility class for working with Java reflection.
 */
public class ReflectionUtility {

    /**
     * Retrieves the names of all declared fields in a class.
     *
     * @param clazz The class to inspect.
     * @return A list of field names.
     */
    public static List<String> getFieldNames(Class<?> clazz) {
        List<String> fieldNames = new ArrayList<>();
        for (Field field : clazz.getDeclaredFields()) {
            field.setAccessible(true);
            fieldNames.add(field.getName());
        }
        return fieldNames;
    }

    /**
     * Retrieves the values of all declared fields of an object.
     *
     * @param obj The object to inspect.
     * @return A list of field values.
     */
    public static List<Object> getFieldValues(Object obj) {
        List<Object> values = new ArrayList<>();
        Class<?> clazz = obj.getClass();
        for (Field field : clazz.getDeclaredFields()) {
            field.setAccessible(true);
            try {
                values.add(field.get(obj));
            } catch (IllegalAccessException e) {
                values.add("N/A");
            }
        }
        return values;
    }
}
