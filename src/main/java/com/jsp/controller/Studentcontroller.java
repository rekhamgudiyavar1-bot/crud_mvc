package com.jsp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.jsp.entity.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

@Controller
public class Studentcontroller {

	@Autowired
	EntityManager entityManager;
	
	@RequestMapping("/reg")
	public String reg()
	{
		return "reg.jsp";
	}
	
	@RequestMapping("/save")
	public String save(Student s) {
		EntityTransaction et=entityManager.getTransaction();
		et.begin();//begin the transaction
		entityManager.persist(s);//save the data to the database with the help of hibernate
		et.commit();
		return "disp.jsp";
	}
	
	
	@RequestMapping("/find")
	//@ResponseBody
	public String find(Model model)
	{
		List<Student> std	=entityManager.createQuery("from Student",Student.class).getResultList();
		//for(Student s:std)
		//{
		//	System.out.println(s.getId());
		//	System.out.println(s.getAge());
		//	System.out.println(s.getName());
		//	System.out.println(s.getClass());
		//}
		model.addAttribute("s",std);
		return "view.jsp";
	}


@RequestMapping("/edit/{id}")
//public String editStudent(@PathVariable("id") int id,Model model) {
		public ModelAndView editStudent(@PathVariable("id")int id) {
	 	ModelAndView  modelAndView =new  ModelAndView ("edit.jsp");
		Student s = entityManager.find(Student.class,id);
		modelAndView.addObject("std",s);
		return  modelAndView ;
}

@RequestMapping("/update")
public String update(Student updatedStudent) {
    Student existing = entityManager.find(Student.class, updatedStudent.getId());
    entityManager.getTransaction().begin();
    existing.setName(updatedStudent.getName());
    existing.setAge(updatedStudent.getAge());
    existing.setClg(updatedStudent.getClg());
    entityManager.getTransaction().commit();
	return "redirect:find";	
}
@RequestMapping("/delete/{id}")
public String deleteStudent(@PathVariable("id") int id) {
	EntityTransaction et = entityManager.getTransaction();
    et.begin();
    Student s = entityManager.find(Student.class, id);
    if (s != null) {
        entityManager.remove(s);
    }
    et.commit();
    return "redirect:/find";
}

}