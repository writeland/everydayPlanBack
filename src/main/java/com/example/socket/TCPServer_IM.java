package com.example.socket;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;
public class TCPServer_IM {
    public static void main(String[] args){
        System.out.println("服务端启动。。。");
        Socket server = null;
        InputStream is = null;
        OutputStream os = null;
//1,创建SocketServer对象，绑定端⼝，等待连接
        try {
            ServerSocket serverSocket = new ServerSocket(8888);
            Scanner sc =new Scanner(System.in);
//2,
            server = serverSocket.accept();
            while(true){
//3,通过Socket获取输⼊流
                is = server.getInputStream();
//4,读取数据
                byte[] buff = new byte[1024];
                int len = is.read(buff);
                String msg = new String(buff, 0, len);
                System.out.println("客户端:"+msg);
//5,服务端回写数据
                os = server.getOutputStream();
//System.out.println("请输⼊服务端信息：");
                String serverMsg = sc.nextLine();
                os.write(serverMsg.getBytes());
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if(os!=null){
                    os.close();
                }
                if(is!=null){is.close();
                }
                if(server!=null){
                    server.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}