package com.blog.Blogging.Project.controller;


import com.blog.Blogging.Project.model.Post;
import org.springframework.ui.Model;
import com.blog.Blogging.Project.repository.PostRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PostController {

    @Autowired
    PostRepo repo;

    @GetMapping("/")
    public String viewHomePage(Model model){
        model.addAttribute("listPosts",repo.findAll());
        return "index";
    }
    @GetMapping("/new")
    public String newPost(Model model){
        model.addAttribute("post",new Post());
        return "new_post";
    }

    //Model - we're packing our data and sending to frontend.
    //@ModelAttribute - to show data on frontend

    @PostMapping("/save")
    public String savePost(@ModelAttribute("post") Post post){
        repo.save(post);
        return "redirect:/";
    }
    @GetMapping("/edit/{id}")
    //@PathVariable - we're taking value from user through path
    public String editPost(@PathVariable int id, Model model){
        model.addAttribute("post", repo.findById(id));
        return "edit_post";
    }
    @PostMapping("/update")
    public String updatePost(@ModelAttribute("post")Post post){
        repo.save(post);
        return"redirect:/";
    }
    @GetMapping("/delete/{id}")
    public String deletePost(@PathVariable int id){
        repo.deleteById(id);
        return "redirect:/";
    }
}
