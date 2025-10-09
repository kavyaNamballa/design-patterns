package design_patterns.creational.singleton;

public class Client {
    public static void main(String[] args) {
        EagerRegistry registry = EagerRegistry.getInstance();
        EagerRegistry registry2 = EagerRegistry.getInstance();
        System.out.println(registry == registry2);
        LazyRegistry lazyRegistry = LazyRegistry.getInstance();
        LazyRegistry lazyRegistry2 = LazyRegistry.getInstance();
        System.out.println(lazyRegistry == lazyRegistry2);
        LazyRegistryUsingInnerClass instance = LazyRegistryUsingInnerClass.getInstance();
        LazyRegistryUsingInnerClass.getInstance();
        LazyRegistryUsingInnerClass.getInstance();
        LazyRegistryUsingInnerClass.getInstance();
    }
}
