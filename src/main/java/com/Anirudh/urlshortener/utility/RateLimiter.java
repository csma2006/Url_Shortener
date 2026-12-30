package com.Anirudh.urlshortener.utility;
import org.springframework.stereotype.Component;
import java.util.concurrent.ConcurrentHashMap;
@Component
public class RateLimiter {
    private static final int MAX_ACCESS = 5;
    private static final long WINDOW_SZ = 60_000;

    private static class Window{
        int count;
        long start;
        Window(int count,long start){
            this.count = count;
            this.start = start;
        }
    }
    private final ConcurrentHashMap<String,Window> Clinets = new ConcurrentHashMap<>();
    public boolean allow(String ip){
        long now =System.currentTimeMillis();
        Window result = Clinets.compute(ip,(key,w) -> {
            if(w == null || now - w.start > WINDOW_SZ) return new Window(1,now);
            w.count+=1;
            return w;
        });
        return result.count <= MAX_ACCESS;
    }
}
