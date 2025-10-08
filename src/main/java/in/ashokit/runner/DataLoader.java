package in.ashokit.runner;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import in.ashokit.entity.CitizenPlan;
import in.ashokit.repo.CitizenPlanRepository;

@Component
public class DataLoader implements ApplicationRunner{
	@Autowired
	private CitizenPlanRepository repo;

	@Override
	public void run(ApplicationArguments args) throws Exception {
		
		repo.deleteAll();
		//cash
		CitizenPlan c1 = new CitizenPlan();
		c1.setCitizenName("John");
		c1.setBenefitAmt(5000.0);
		c1.setGender("Male");
		c1.setPlanStatus("Approved");
		c1.setPlanStartDate(LocalDate.now());
		c1.setPlanEndDate(LocalDate.now().plusMonths(6));
		c1.setPlanName("Cash");
		
		CitizenPlan c2 = new CitizenPlan();
		c2.setCitizenName("Smith");
		c2.setBenefitAmt(5000.0);
		c2.setGender("Male");
		c2.setPlanStatus("Denied");
		c2.setPlanName("Cash");
		c2.setDenialReason("Rental Income");
		
		CitizenPlan c3 = new CitizenPlan();
		c3.setCitizenName("Cathy");
		c3.setBenefitAmt(5000.0);
		c3.setGender("Fe-Male");
		c3.setPlanStatus("Terminated");
		c3.setPlanName("Cash");
		c3.setPlanStartDate(LocalDate.now().minusMonths(4));
		c3.setPlanEndDate(LocalDate.now().plusMonths(6));
		c3.setTerminatedDate(LocalDate.now());
		c3.setTerminationRsn("Employed");
		//food
		CitizenPlan c4 = new CitizenPlan();
		c4.setCitizenName("David");
		c4.setBenefitAmt(4000.0);
		c4.setGender("Male");
		c4.setPlanStatus("Approved");
		c4.setPlanStartDate(LocalDate.now());
		c4.setPlanEndDate(LocalDate.now().plusMonths(6));
		c4.setPlanName("Food");
		
		CitizenPlan c5 = new CitizenPlan();
		c5.setCitizenName("Robert");
		c5.setGender("Male");
		c5.setPlanStatus("Denied");
		c5.setPlanName("Food");
		c5.setDenialReason("Rental Income");
		
		CitizenPlan c6 = new CitizenPlan();
		c6.setCitizenName("Orlen");
		c6.setBenefitAmt(5000.0);
		c6.setGender("Fe-Male");
		c6.setPlanStatus("Terminated");
		c6.setPlanName("Food");
		c6.setPlanStartDate(LocalDate.now().minusMonths(4));
		c6.setPlanEndDate(LocalDate.now().plusMonths(6));
		c6.setTerminatedDate(LocalDate.now());
		c6.setTerminationRsn("Employed");
		
		//medical
		CitizenPlan c7 = new CitizenPlan();
		c7.setCitizenName("Charles");
		c7.setBenefitAmt(4000.0);
		c7.setGender("Male");
		c7.setPlanStatus("Approved");
		c7.setPlanStartDate(LocalDate.now());
		c7.setPlanEndDate(LocalDate.now().plusMonths(6));
		c7.setPlanName("Medical");
		
		CitizenPlan c8 = new CitizenPlan();
		c8.setCitizenName("Buttler");
		c8.setGender("Male");
		c8.setPlanStatus("Denied");
		c8.setPlanName("Medical");
		c8.setDenialReason("Rental Income");
		
		CitizenPlan c9 = new CitizenPlan();
		c9.setCitizenName("Neel");
		c9.setBenefitAmt(5000.0);
		c9.setGender("Fe-Male");
		c9.setPlanStatus("Terminated");
		c9.setPlanName("Medical");
		c9.setPlanStartDate(LocalDate.now().minusMonths(4));
		c9.setPlanEndDate(LocalDate.now().plusMonths(6));
		c9.setTerminatedDate(LocalDate.now());
		c9.setTerminationRsn("Employed");
		//Emploment
		
		CitizenPlan c10 = new CitizenPlan();
		c10.setCitizenName("Steve");
		c10.setBenefitAmt(4000.0);
		c10.setGender("Male");
		c10.setPlanStatus("Approved");
		c10.setPlanStartDate(LocalDate.now());
		c10.setPlanEndDate(LocalDate.now().plusMonths(6));
		c10.setPlanName("Employment");
		
		CitizenPlan c11 = new CitizenPlan();
		c11.setCitizenName("Moris");
		c11.setGender("Male");
		c11.setPlanStatus("Denied");
		c11.setPlanName("Employment");
		c11.setDenialReason("Rental Income");
		
		CitizenPlan c12 = new CitizenPlan();
		c12.setCitizenName("Gibbs");
		c12.setBenefitAmt(5000.0);
		c12.setGender("Fe-Male");
		c12.setPlanStatus("Terminated");
		c12.setPlanName("Employment");
		c12.setPlanStartDate(LocalDate.now().minusMonths(4));
		c12.setPlanEndDate(LocalDate.now().plusMonths(6));
		c12.setTerminatedDate(LocalDate.now());
		c12.setTerminationRsn("Employed");
		
		List<CitizenPlan> list = Arrays.asList(c1,c2,c3,c4,c5,c6,c7,c8,c9,c10,c11,c12);
		repo.saveAll(list);
	}

}
