package com.allobank.finance.service;
import com.allobank.finance.exception.InvalidResourceException;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import java.util.Map;

@Component
public class InMemoryStore {
    private volatile Map<String, Object> data = Map.of();
    public void init(Map<String, Object> newData) {
        this.data = Map.copyOf(newData);
    }
    public Object getData(String key) {
        Object datas = data.get(key);
        if(null == datas){
            throw new InvalidResourceException(key);
        }
        return datas;
    }
    public Map<String, Object> getAll() {
        return data;
    }
}
