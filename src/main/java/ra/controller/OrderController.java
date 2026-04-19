package ra.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;
import ra.model.OrderDto;

@Controller
@SessionAttributes("orderDto")
public class OrderController {

    @PostMapping("/checkout")
    public String finishOrder(@ModelAttribute("orderDto") OrderDto orderDto, SessionStatus status) {


        status.setComplete();

        return "order-success";
    }
}
