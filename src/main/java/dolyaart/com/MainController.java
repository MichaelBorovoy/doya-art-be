package dolyaart.com;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/main")
public class MainController {
    public ResponseEntity<String> home() {
        return ResponseEntity.ok("test");
    }
}
