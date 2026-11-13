package employee_api;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    @GetMapping
    public List<Map<String, Object>> getEmployees() {
        return List.of(
            Map.of(
                "id", 1,
                "name", "Deepak",
                "department", "Platform Engineering"
            ),
            Map.of(
                "id", 2,
                "name", "John",
                "department", "DevOps"
            )
        );
    }
}