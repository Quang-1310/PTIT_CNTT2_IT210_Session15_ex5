package ra.edu.ptit_cntt2_it210_session15_ex5.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ra.edu.ptit_cntt2_it210_session15_ex5.service.VoucherService;

@Controller
public class VoucherController {
    @Autowired
    private VoucherService voucherService;

    @GetMapping("/checkout")
    public String showCheckoutPage() {
        return "checkout";
    }

    @PostMapping("/apply-voucher")
    public String handleApplyVoucher(@RequestParam String code, RedirectAttributes ra) {
        Long currentUserId = 1L;

        try {
            voucherService.applyVoucher(code, currentUserId);
            ra.addFlashAttribute("successMsg", "Áp dụng mã thành công!");
        } catch (Exception e) {
            ra.addFlashAttribute("errorMsg", e.getMessage());
        }
        return "redirect:/checkout";
    }

}
