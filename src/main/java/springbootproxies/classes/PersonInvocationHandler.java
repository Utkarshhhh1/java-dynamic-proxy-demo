package springbootproxies.classes;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

public class PersonInvocationHandler  implements InvocationHandler {
    private Person person;
    public PersonInvocationHandler(Person person){
        this.person = person;
    }
    @Override
    public Object invoke(Object proxy, Method method, Object[]args)throws Throwable{
        System.out.println("hii (I am the Proxy!)");

        // 2. THE MISSING PIECE: Call the method on the real object
        // 'person' is the real object (Man)
        // 'args' are the arguments passed (e.g., "Mohan")
        Object result = method.invoke(person, args);

        // 3. Return the result (so the program can continue)
        return result;
    }
}
