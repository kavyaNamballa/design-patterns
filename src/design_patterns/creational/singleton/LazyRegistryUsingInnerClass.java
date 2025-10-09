package design_patterns.creational.singleton;

public class LazyRegistryUsingInnerClass {
    private LazyRegistryUsingInnerClass() {
        System.out.println("Constructing LazyRegistryUsingInnerClass");
    }

    private static class RegistryHolder {
        private static final LazyRegistryUsingInnerClass INSTANCE = new LazyRegistryUsingInnerClass();
    }

    public static LazyRegistryUsingInnerClass getInstance() {
        return RegistryHolder.INSTANCE;
    }
}
