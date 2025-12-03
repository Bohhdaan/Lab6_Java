public class TestRunner {
    @FunctionalInterface
    public interface TestCase {
        void run() throws Exception;
    }

    public static void runTest(String name, TestCase testCase) {
        try {
            testCase.run();
            System.out.println("[PASS] " + name);
        } catch (Throwable e) {
            System.out.println("[FAIL] " + name + " -> " + e.getMessage());
        }
    }
}
