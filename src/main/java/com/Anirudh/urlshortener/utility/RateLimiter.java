package com.Anirudh.urlshortener.utility;
import java.util.concurrent.ConcurrentHashMap;
public class RateLimiter {
    private static final int MAX_ACCESS = 5;
    private static final long WINDOW_SZ = 60_000;

    private static class window{
        int count;
        long start;
        window(int count,long start){
            this.count = count;
            this.start = start;
        }
    }
    private final ConcurrentHashMap<String,window> Clinets = new ConcurrentHashMap<>();
    public boolean allow(String ip){
        long now =System.currentTimeMillis();
        window result = Clinets.compute(ip,(key,w) -> {
            if(w == null || now - w.start > WINDOW_SZ) return new window(1,now);
            w.count+=1;
            return w;
        });
        return result.count <= MAX_ACCESS;
    }
    public static void main(String[] args) {
        RateLimiter rl = new RateLimiter();
        for (int i = 1; i <= 7; i++) {
            System.out.println(i + ": " + rl.allow("1.1.1.1"));
        }
        System.out.println("other ip: " + rl.allow("2.2.2.2"));
    }
}
