package com.text_editor.server.session;

import com.text_editor.common.utils.Constants;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SessionInfo  {
    private String hostId;
    private String sessionId;
    private int MAX_CONNECTIONS = Constants.CONNECTION_POOL_SIZE;
}
