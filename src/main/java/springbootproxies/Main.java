package springbootproxies;

import springbootproxies.classes.Man;
import springbootproxies.classes.Person;
import springbootproxies.classes.PersonInvocationHandler;

import java.lang.reflect.Proxy;

public class Main {
    public static void main(String[] args) {

Man mohan = new Man("Utkarsh Singh", 21, "Prayagraj", "India");
        ClassLoader mohanClassLoader = mohan.getClass().getClassLoader();
        Class[] interfaces = mohan.getClass().getInterfaces();
        Person proxyMohan = (Person) Proxy.newProxyInstance(mohanClassLoader, interfaces, new PersonInvocationHandler(mohan));
        // 3. CALL THE PROXY (This is the important part!)
        // Do NOT use 'mohan.introduce()' -> that bypasses the proxy.
        // Use 'proxyMohan.introduce()' -> this triggers the handler.

        System.out.println("--- Starting Proxy Calls ---");
        proxyMohan.introduce();
        proxyMohan.sayAge();
        proxyMohan.sayWhereFrom();
    }
}