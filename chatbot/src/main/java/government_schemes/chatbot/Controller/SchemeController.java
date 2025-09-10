package government_schemes.chatbot.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import government_schemes.chatbot.Entity.Scheme;
import government_schemes.chatbot.Service.SchemeService;

@RestController
@RequestMapping("/scheme")
public class SchemeController {

	@Autowired
    private SchemeService service;

    @GetMapping
    public List<Scheme> getAllSchemes() {
        return service.getAllSchemes();
    }

    @GetMapping("/{id}")
    public Optional<Scheme> getSchemeById(@PathVariable int id) {
        return service.getSchemeById(id);
    }

    @PostMapping
    public Scheme addScheme(@RequestBody Scheme scheme) {
        return service.addScheme(scheme);
    }

    @PutMapping("/{id}")
    public Scheme updateScheme(@PathVariable int id, @RequestBody Scheme scheme) {
        return service.updateScheme(id, scheme);
    }

    @DeleteMapping("/{id}")
    public String deleteScheme(@PathVariable int id) {
        service.deleteScheme(id);
        return "Scheme with ID " + id + " deleted successfully.";
    }

    @GetMapping("/search")
    public List<Scheme> searchSchemes(@RequestParam String keyword) {
        return service.searchSchemes(keyword);
    }
}
