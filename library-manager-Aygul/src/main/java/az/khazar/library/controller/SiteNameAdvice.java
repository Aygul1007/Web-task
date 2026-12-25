package az.khazar.library.controller;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

/** Puts siteName into the Model of every page. */
@ControllerAdvice
public class SiteNameAdvice {

    @ModelAttribute("siteName")
    public String siteName() {
        return "Khazar Library";
    }
}
