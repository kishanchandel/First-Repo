package TestngDemo;


import org.testng.annotations.*;

public class AnnotationDemo {

    // ─── Suite Level ───────────────────────────────────────────
    @BeforeSuite
    public void beforeSuite() {
        System.out.println("@BeforeSuite  - Runs once before ALL tests in the suite");
    }

    @AfterSuite
    public void afterSuite() {
        System.out.println("@AfterSuite   - Runs once after ALL tests in the suite");
    }

    // ─── Test Level ────────────────────────────────────────────
    @BeforeTest
    public void beforeTest() {
        System.out.println("@BeforeTest   - Runs before each <test> tag in XML");
    }

    @AfterTest
    public void afterTest() {
        System.out.println("@AfterTest    - Runs after each <test> tag in XML");
    }

    // ─── Class Level ───────────────────────────────────────────
    @BeforeClass
    public void beforeClass() {
        System.out.println("@BeforeClass  - Runs once before the first method in this class");
    }

    @AfterClass
    public void afterClass() {
        System.out.println("@AfterClass   - Runs once after the last method in this class");
    }

    // ─── Method Level ──────────────────────────────────────────
    @BeforeMethod
    public void beforeMethod() {
        System.out.println("@BeforeMethod - Runs before each @Test method");
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("@AfterMethod  - Runs after each @Test method");
    }

    // ─── Test Methods ──────────────────────────────────────────
    @Test
    public void testOne() {
        System.out.println("@Test         - testOne executed");
    }

    @Test
    public void testTwo() {
        System.out.println("@Test         - testTwo executed");
    }
}
