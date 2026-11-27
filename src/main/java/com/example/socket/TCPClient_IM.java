package com.example.socket;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Scanner;
public class TCPClient_IM {
    public static void main(String[] args) {
        System.out.println("客户端启动。。。。");
        Scanner sc = new Scanner(System.in);
        Socket client = null;
        OutputStream os = null;
        InputStream is = null;
        try {
//1,创建Socket对象，连接到指定的服务端
            client = new Socket("localhost",8888);
            while(true){
//2,通过socket对象获取输出流，给服务端发送消息
                os = client.getOutputStream();
//System.out.println("请录⼊客户端的消息：");
                String input = sc.nextLine();
                os.write((input).getBytes());
//3，获取服务器发送的消息
                is = client.getInputStream();
//4,读取数据
                byte[] buff = new byte[1024];
                int len = is.read(buff);
                String msg = new String(buff, 0, len);
                System.out.println("服务端："+msg);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }finally {
            try {
                if(is!=null){
                    is.close();
                }
                if(os!=null){
                    os.close();
                }
                if(client!=null){
                    client.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}