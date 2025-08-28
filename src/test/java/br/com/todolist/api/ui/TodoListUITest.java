package br.com.todolist.api.ui;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;


public class TodoListUITest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void setUp() {
        // O WebDriverManager configura o driver do Chrome automaticamente
        WebDriverManager.chromedriver().setup();
        // Inicializa o navegador Chrome
        driver = new ChromeDriver();
        // Define um tempo de espera explícito de 10 segundos
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterEach
    void tearDown() {
        // Fecha o navegador após cada teste
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void shouldAddAndThenRemoveTask() throws InterruptedException {
        driver.get("http://localhost:4200");


        // Espera um pouco para a lista inicial carregar da API
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("task-list")));
        // Conta quantos elementos '.task-item' existem inicialmente
        List<WebElement> initialTasks = driver.findElements(By.className("task-item"));
        int initialTaskCount = initialTasks.size();

        //etapa de adição
        WebElement taskInput = driver.findElement(By.id("new-task-input"));
        WebElement addButton = wait.until(ExpectedConditions.elementToBeClickable(By.className("add-btn")));
        String taskDescription = "Tarefa de Teste com Selenium " + System.currentTimeMillis(); // ID único para evitar conflitos

        taskInput.sendKeys(taskDescription);
        Thread.sleep(1000); // Pequena pausa para visualização
        addButton.click();

        // verificação de adição
        // A nova verificação: espera-se que o número de tarefas seja o inicial + 1
        By allTasksLocator = By.className("task-item");
        wait.until(ExpectedConditions.numberOfElementsToBe(allTasksLocator, initialTaskCount + 1));

        // Etapa de remoção
        By newTaskLocator = By.xpath("//span[contains(text(), '" + taskDescription + "')]");
        WebElement newTaskSpan = driver.findElement(newTaskLocator);
        WebElement removeButton = newTaskSpan.findElement(By.xpath("../button"));
        Thread.sleep(1000); // Pequena pausa para visualização
        removeButton.click();

        // verificação de remoção
        // A verificação final: espera-se que o número de tarefas volte a ser o inicial
        wait.until(ExpectedConditions.numberOfElementsToBe(allTasksLocator, initialTaskCount));
        System.out.println("Teste concluído com sucesso!");
    }
}