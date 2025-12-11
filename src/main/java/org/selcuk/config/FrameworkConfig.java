package org.selcuk.config;

import org.aeonbits.owner.Config;
@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
    "system:properties",
    "system:env",
    "classpath:config.properties"
})
public interface FrameworkConfig extends Config {
    // ==================== Application Settings ====================

    /**
     * Base URL of the application under test.
     * Can be overridden via system property: -Dbase.url=...
     */
    @Key("base.url")
    @DefaultValue("https://tutorialsninja.com/demo/")
    String baseUrl();
    /**
     * Default timeout in milliseconds for page operations.
     */
    @Key("timeout.explicit")
    @DefaultValue("10000")
    int explicitTimeout();
    /**
     * Page load timeout in milliseconds.
     */
    @Key("timeout.page.load")
    @DefaultValue("60000")
    int pageLoadTimeout();

    // ==================== Browser Settings ====================

    /**
     * Browser type: chromium, firefox, webkit
     */
    @Key("browser.type")
    @DefaultValue("chromium")
    String browserType();

    /**
     * Run browser in headless mode.
     */
    @Key("browser.headless")
    @DefaultValue("true")
    boolean headless();

    /**
     * Browser window width.
     */
    @Key("browser.width")
    @DefaultValue("1920")
    int browserWidth();

    /**
     * Browser window height.
     */
    @Key("browser.height")
    @DefaultValue("1080")
    int browserHeight();

    /**
     * Slow motion delay in milliseconds (for debugging).
     */
    @Key("browser.slowmo")
    @DefaultValue("0")
    int slowMo();

    /**
     * Enable browser tracing.
     */
    @Key("browser.tracing")
    @DefaultValue("false")
    boolean enableTracing();

    /**
     * Enable video recording.
     */
    @Key("browser.video")
    @DefaultValue("false")
    boolean enableVideo();

    // ==================== Screenshot Settings ====================

    /**
     * Take screenshot on test failure.
     */
    @Key("screenshot.on.failure")
    @DefaultValue("true")
    boolean screenshotOnFailure();

    /**
     * Screenshot directory path.
     */
    @Key("screenshot.path")
    @DefaultValue("target/screenshots")
    String screenshotPath();

    // ==================== Retry Settings ====================

    /**
     * Number of retry attempts for failed tests.
     */
    @Key("retry.count")
    @DefaultValue("1")
    int retryCount();

    /**
     * Enable retry on failure.
     */
    @Key("retry.enabled")
    @DefaultValue("true")
    boolean retryEnabled();

    // ==================== Parallel Execution Settings ====================

    /**
     * Parallel execution mode: none, methods, tests, classes, instances.
     */
    @Key("parallel.mode")
    @DefaultValue("none")
    String parallelMode();

    /**
     * Thread count for parallel execution.
     */
    @Key("thread.count")
    @DefaultValue("1")
    int threadCount();

    // ==================== Logging Settings ====================

    /**
     * Log level: TRACE, DEBUG, INFO, WARN, ERROR.
     */
    @Key("log.level")
    @DefaultValue("INFO")
    String logLevel();

    /**
     * Enable detailed step logging.
     */
    @Key("log.steps.enabled")
    @DefaultValue("true")
    boolean logStepsEnabled();

    // ==================== Test Data Settings ====================

    /**
     * Valid email for login tests.
     */
    @Key("testdata.valid.email")
    @DefaultValue("amotoori3@gmail.com")
    String validEmail();

    /**
     * Valid password for login tests.
     */
    @Key("testdata.valid.password")
    @DefaultValue("12345")
    String validPassword();

    /**
     * Invalid email for negative tests.
     */
    @Key("testdata.invalid.email")
    @DefaultValue("invalid@test.com")
    String invalidEmail();

    /**
     * Invalid password for negative tests.
     */
    @Key("testdata.invalid.password")
    @DefaultValue("wrongpassword")
    String invalidPassword();

    // ==================== Environment Settings ====================

    /**
     * Environment name: dev, qa, staging, prod.
     */
    @Key("environment")
    @DefaultValue("qa")
    String environment();

    /**
     * Enable API mocking.
     */
    @Key("mock.enabled")
    @DefaultValue("false")
    boolean mockEnabled();
}
