import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class App {
    public static void main(String[] args) throws Exception {
        Map<Integer, String> map = new LinkedHashMap<>();
        //Map<Integer, String> map = new TreeHashMap<>();
        //Map<Integer, String> map = new HashMap<>();

        map.put(1, "Mouse");
        map.put(2, "Teclado");
        map.put(0, "USB");
        map.put(3,"Botoncito");
        map.put(1,"Mouse Gamer");
        map.put(10, "test");

        System.out.println(map);
        String value = map.get(0);
        System.out.println(value);

        boolean exist = map.containsKey(5);
        System.out.println("Existe la key 5? "+exist);


        for(Map.Entry<Integer, String> entry : map.entrySet()){
            System.out.println("Clave: "+entry.getKey() + "El valor es: "+entry.getValue());
        }
        int size = map.size();
        System.out.println("El tamaño es de: "+size);
    }
}
