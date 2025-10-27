package com.sky.websocket;

import org.springframework.stereotype.Component;
import javax.websocket.OnClose;
import javax.websocket.OnMessage;
import javax.websocket.OnOpen;
import javax.websocket.Session;
import javax.websocket.server.PathParam;
import javax.websocket.server.ServerEndpoint;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/**
 * WebSocketサービス
 */
@Component
@ServerEndpoint("/ws/{sid}")
public class WebSocketServer {

    // セッションオブジェクトを保存
    private static Map<String, Session> sessionMap = new HashMap();

    /**
     * 接続確立成功時に呼び出されるメソッド
     */
    @OnOpen
    public void onOpen(Session session, @PathParam("sid") String sid) {
        System.out.println("クライアント：" + sid + "接続確立");
        sessionMap.put(sid, session);
    }

    /**
     * クライアントからのメッセージ受信後に呼び出されるメソッド
     *
     * @param message クライアントから送信されたメッセージ
     */
    @OnMessage
    public void onMessage(String message, @PathParam("sid") String sid) {
        System.out.println("クライアント：" + sid + "からのメッセージを受信:" + message);
    }

    /**
     * 接続クローズ時に呼び出されるメソッド
     *
     * @param sid
     */
    @OnClose
    public void onClose(@PathParam("sid") String sid) {
        System.out.println("接続切断:" + sid);
        sessionMap.remove(sid);
    }

    /**
     * 全体送信
     *
     * @param message
     */
    public void sendToAllClient(String message) {
        Collection<Session> sessions = sessionMap.values();
        for (Session session : sessions) {
            try {
                //サーバーからクライアントにメッセージを送信
                session.getBasicRemote().sendText(message);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

}
