//package org.jeecg.modules.iot.manage.websocket;
//
//import jakarta.websocket.*;
//import jakarta.websocket.server.PathParam;
//import jakarta.websocket.server.ServerEndpoint;
//import lombok.extern.slf4j.Slf4j;
//import org.jeecg.common.constant.WebsocketConst;
//import org.springframework.scheduling.annotation.Scheduled;
//import org.springframework.stereotype.Component;
//
//import java.util.Map;
//import java.util.concurrent.ConcurrentHashMap;
//
///**
// * @author Mr.M
// * @version 1.0
 
// * @date 2025/9/22 18:43
// */
//@Component
//@Slf4j
//@ServerEndpoint("/testwebsocket/{userId}")
//public class WebSocketTest {
 
//    private static ConcurrentHashMap<String, Session> sessionPool = new ConcurrentHashMap<>();
//
//
//
 
//    @OnOpen
//    public void onOpen(Session session, @PathParam(value = "userId") String userId) {
//        try {
//            sessionPool.put(userId, session);
 
//        } catch (Exception e) {
//        }
//    }
//
//    @OnClose
//    public void onClose(@PathParam("userId") String userId) {
//        try {
//            sessionPool.remove(userId);
 
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    /**
 
//     *
//     * @param userId
//     * @param message
//     */
//    public void pushMessage(String userId, String message) {
//        for (Map.Entry<String, Session> item : sessionPool.entrySet()) {
 
 
//            if (item.getKey().contains(userId)) {
//                Session session = item.getValue();
//                try {
 
//                    synchronized (session){
 
//                        session.getBasicRemote().sendText(message);
//                    }
 
//                } catch (Exception e) {
//                    log.error(e.getMessage(),e);
//                }
//            }
//        }
//    }
//
//    /**
 
//     */
//    public void pushMessage(String message) {
//        try {
//            for (Map.Entry<String, Session> item : sessionPool.entrySet()) {
//                try {
//                    item.getValue().getAsyncRemote().sendText(message);
//                } catch (Exception e) {
//                    log.error(e.getMessage(), e);
//                }
//            }
 
//        } catch (Exception e) {
//            log.error(e.getMessage(), e);
//        }
//    }
//
//
//    /**
 
//     */
//    @OnMessage
//    public void onMessage(String message, @PathParam(value = "userId") String userId) {
//        if(!"ping".equals(message) && !WebsocketConst.CMD_CHECK.equals(message)){
 
//            this.pushMessage(userId, "to:"+message);
//        }else{
 
 
//            this.pushMessage(userId, "ping");
 
//        }
//
////        //------------------------------------------------------------------------------
////        JSONObject obj = new JSONObject();
 
////        obj.put(WebsocketConst.MSG_CMD, WebsocketConst.CMD_CHECK);
 
 
////        this.pushMessage(userId, obj.toJSONString());
////        //------------------------------------------------------------------------------
//    }
//
//    /**
 
//     *
//     * @param session
//     * @param t
//     */
//    @OnError
//    public void onError(Session session, Throwable t) {
 
//        t.printStackTrace();
//    }
 
//
//
//    /**
 
//     *
//     * @param userIds
//     * @param message
//     */
//    public void sendMessage(String[] userIds, String message) {
//        for (String userId : userIds) {
//            pushMessage(userId, message);
//        }
//    }
//
//}
