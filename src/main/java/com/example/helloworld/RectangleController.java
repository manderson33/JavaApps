package com.example.helloworld;

/**
 * @author marilounanderson on 19/05/2026
 */

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RectangleController {

    @GetMapping("/rectangle")
    public String calculate(
            @RequestParam double length,
            @RequestParam double width) {

        double area = length * width;
        double perimeter = 2 * (length + width);

        return "<html><body style='font-family:Arial; text-align:center; padding:60px;'>"
                + "<h1>Rectangle Results</h1>"
                + "<p><b>Length:</b> " + length + "</p>"
                + "<p><b>Width:</b> " + width + "</p>"
                + "<p><b>Area:</b> " + area + "</p>"
                + "<p><b>Perimeter:</b> " + perimeter + "</p>"
                + "<br><a href='/rectangle.html'>Go Back</a>"
                + "</body></html>";
    }

}