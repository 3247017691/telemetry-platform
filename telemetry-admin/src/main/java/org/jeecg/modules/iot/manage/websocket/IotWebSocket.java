package org.jeecg.modules.iot.manage.websocket;

import jakarta.websocket.*;
import jakarta.websocket.server.PathParam;
import jakarta.websocket.server.ServerEndpoint;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.base.BaseMap;
import org.jeecg.common.constant.WebsocketConst;
import org.jeecg.common.modules.redis.client.JeecgRedisClient;
import org.jeecg.modules.message.websocket.WebSocket;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

@Slf4j
@Component
@ServerEndpoint("/iotwebsocket/{userId}")
public class IotWebSocket {

 
    private static ConcurrentHashMap<String, Session> sessionPool = new ConcurrentHashMap<>();



 
    @OnOpen
    public void onOpen(Session session, @PathParam(value = "userId") String userId) {
        try {
            sessionPool.put(userId, session);
            log.debug("[System WebSocket]Theres anewconnection.Total.:" + sessionPool.size());
        } catch (Exception e) {
        }
    }

    @OnClose
    public void onClose(@PathParam("userId") String userId) {
        try {
            sessionPool.remove(userId);
            log.debug("[System WebSocket]Connectiondisconnected,total:" + sessionPool.size());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }







    public void pushMessage(String userId, String message) {
        for (Map.Entry<String, Session> item : sessionPool.entrySet()) {
 
 
            if (item.getKey().contains(userId)) {
                Session session = item.getValue();
                try {
 
                    synchronized (session){
                        log.debug("[System WebSocket]SendSingleMessage:" + message);
                        session.getBasicRemote().sendText(message);
                    }
 
                } catch (Exception e) {
                    log.error(e.getMessage(),e);
                }
            }
        }
    }




    public void pushMessage(String message) {
        try {
            for (Map.Entry<String, Session> item : sessionPool.entrySet()) {
                try {
                    item.getValue().getAsyncRemote().sendText(message);
                } catch (Exception e) {
                    log.error(e.getMessage(), e);
                }
            }
            log.debug("[System WebSocket]GroupMessage:" + message);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
    }





    @OnMessage
    public void onMessage(String message, @PathParam(value = "userId") String userId) {
        if(!"ping".equals(message) && !WebsocketConst.CMD_CHECK.equals(message)){
            log.debug("[System WebSocket]ClientMessageReceived:" + message);
            this.pushMessage(userId, "to:"+message);
        }else{
            log.debug("[System WebSocket]ClientMessageReceived:" + message);
 
            this.pushMessage(userId, "ping");
 
        }

//        //------------------------------------------------------------------------------
//        JSONObject obj = new JSONObject();
 
//        obj.put(WebsocketConst.MSG_CMD, WebsocketConst.CMD_CHECK);
 
 
//        this.pushMessage(userId, obj.toJSONString());
//        //------------------------------------------------------------------------------
    }







    @OnError
    public void onError(Session session, Throwable t) {
        log.warn("[System WebSocket]Messageerror");
        t.printStackTrace();
    }







    public void sendMessage(String[] userIds, String message) {
        for (String userId : userIds) {
            pushMessage(userId, message);
        }
    }

}
