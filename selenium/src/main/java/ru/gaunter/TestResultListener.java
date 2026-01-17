package ru.gaunter;


import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;
import ru.gaunter.tests.BaseTest;

public class TestResultListener implements TestWatcher {
    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        BaseTest testInstance = (BaseTest) context.getRequiredTestInstance();
        testInstance.takeScreenshot(context.getDisplayName());
        System.out.println("Тест упал: " + context.getDisplayName());
        System.out.println("Ошибка: " + cause.getMessage());
    }
}
