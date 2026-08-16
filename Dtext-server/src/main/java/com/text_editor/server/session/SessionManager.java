package com.text_editor.server.session;

import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;

import com.text_editor.common.utils.Constants;

public class SessionManager {

    private static  SessionManager sessionPool = null;
   // private List<SessionInfo> sessioInfoList = new ArrayBlockingQueue<>(Constants.MAX_SESSIONS);
    private SessionManager(){}

    public static synchronized SessionManager getInstance(){
        if(sessionPool == null){
            sessionPool = new SessionManager();
        }
        return sessionPool;
    }

    
}
