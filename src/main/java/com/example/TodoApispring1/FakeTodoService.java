package com.example.TodoApispring1;

import org.springframework.stereotype.Service;

@Service("fakeTodoService")
public class FakeTodoService implements TodoService{

    @TimeMonitor
    @Override
    public String doSomething() {
        for(long i=0;i<100000;i++){}
        return "Something";
    }
}
