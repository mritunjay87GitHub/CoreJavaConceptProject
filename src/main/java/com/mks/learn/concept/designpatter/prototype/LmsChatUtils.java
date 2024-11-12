package com.mks.learn.concept.designpatter.prototype;

import java.util.HashMap;
import java.util.Map;

public class LmsChatUtils {

    private static Map<Integer, LmsChatContentService> map = new HashMap<>();

    public static LmsChatContentService getInstance(int objectId) throws CloneNotSupportedException {
        LmsChatContentService lmsChatContentService = map.get(objectId);
        return (LmsChatContentService) lmsChatContentService.clone();
    }

    public static void  loadChache() {
        FacultyChatServiceImpl facultyChatService = new FacultyChatServiceImpl();
        facultyChatService.setObjectId(1);
        map.put(facultyChatService.getObjectId(), facultyChatService);

        MentorChatServiceImpl mentorChatServiceImpl = new MentorChatServiceImpl();
        mentorChatServiceImpl.setObjectId(2);
        map.put(mentorChatServiceImpl.getObjectId(), mentorChatServiceImpl);

        StudentChatServiceImpl studentChatServiceImpl = new StudentChatServiceImpl();
        studentChatServiceImpl.setObjectId(3);
        map.put(studentChatServiceImpl.getObjectId(), studentChatServiceImpl);
    }
}
