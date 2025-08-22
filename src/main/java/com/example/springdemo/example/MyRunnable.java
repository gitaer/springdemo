//package com.example.springdemo.example;
//import java.util.concurrent.locks.Lock;
//import java.util.concurrent.locks.ReentrantLock;
//
//public class MyRunnable implements Runnable {
//    int count = 0;
//    Lock lock = new ReentrantLock();
//
//    @Override
//    public void run() {
//        while (true) {
//            lock.lock();
//            try {
//                if (count >= 100) {
//                    break;
//                }
//                // 模拟一些工作
//                Thread.sleep(10);
//                count++;
//                System.out.println(Thread.currentThread().getName() + " " + count);
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//                // 处理中断
//                Thread.currentThread().interrupt();
//                break;
//            } finally {
//                lock.unlock();
//            }
//            // 在锁外做一些不涉及共享资源的工作
//            try {
//                Thread.sleep(1);
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//                break;
//            }
//        }
//    }
//}