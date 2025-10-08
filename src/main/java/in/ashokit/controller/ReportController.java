package in.ashokit.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import in.ashokit.entity.CitizenPlan;
import in.ashokit.request.SearchRequest;
import in.ashokit.service.ReportService;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class ReportController { 
	@Autowired
	private ReportService service; 
	
	
	@GetMapping("/pdf")
	public void pdfExport(HttpServletResponse response, Model model) throws Exception{
		response.setContentType("application/pdf");
		response.addHeader("Content-Disposition", "attachment; filename=plans.pdf");
		boolean status = service.exportPdf(response);
		if (status){
			model.addAttribute("msg", "Pdfreport Sent Successfully to your Email");
		}
	
		
	}
	
	@GetMapping("/excel")
	public void excelExport(HttpServletResponse response, Model model) throws Exception{
		response.setContentType("application/octet-stream");
		response.addHeader("Content-Disposition", "attachment; filename=plans.xls");
		boolean status = service.exportExcel(response);
		if (status){
			model.addAttribute("msg", "Excelreport Sent Successfully to your Email");
		}
		
	}
	
	
	@PostMapping("/search")
	public String handleSearch(SearchRequest search, Model model) {
		List<CitizenPlan> plans = service.search(search);
		model.addAttribute("plans", plans);
		model.addAttribute("search",search);
		init(model);
		return "index"; 
		 
	}
	
	
	
	/*
	 * This method will load the index page
	 * @param model
	 * return String 
	 *
	 * */
	
	@GetMapping("/")
	public String indexPage( Model model ) {
		// MOdel is used to data from controller to UI
		model.addAttribute("search", new SearchRequest());
		init(model);
		return "index";
	}

	private void init(Model model) {
		//model.addAttribute("search", new SearchRequest());

		model.addAttribute("names", service.getplanNames());
		model.addAttribute("status", service.getPlanStatus());
	}

}
