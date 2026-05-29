package com.app;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.app.entity.Register;
import com.app.entity.Todo;
import com.app.repository.Dao;

@Controller
public class HomeController {
	@Autowired
	Dao dao;
	
	@GetMapping("/home")
	public String homepage() {
		return "Home";
	}
	@GetMapping("/register")
	public String registerpage() {
		return "Register";
	}
	@GetMapping("/login")
	public String loginpage() {
		return "Login";
	}

    @PostMapping("/registerdata")
    public String register(@ModelAttribute Register user) {
        dao.save(user);
        return "Login";
    }

    @RequestMapping(path = "/welcome",method = RequestMethod.POST)
    public String login( @RequestParam("email") String email, @RequestParam("password") String password, Model model) {
    	
        Register user = dao.findByEmailAndPassword(email, password);
        if (user != null) {
        	List<Todo> todos = dao.getAllTodos();
            model.addAttribute("todos", todos);
            return "Todo";
        } else {
            model.addAttribute("error", "Invalid credentials");
            return "Login";
        }
    }
    
    @PostMapping("/addtodo")
    public String addTodo(@RequestParam("task") String task, @RequestParam("status") String status,Model model) {
        Todo todo = new Todo();
        todo.setTask(task);
        todo.setStatus(status);

        dao.saveTodo(todo);

        List<Todo> todos = dao.getAllTodos();
        model.addAttribute("todos", todos);

        return "Todo";
    }
    
 // DELETE
    @PostMapping("/deleteTodo")
    public String deleteTodo(@RequestParam("id") int id, Model model) {

        dao.deleteTodo(id);

        List<Todo> todos = dao.getAllTodos();
        model.addAttribute("todos", todos);

        return "Todo";
    }
}
