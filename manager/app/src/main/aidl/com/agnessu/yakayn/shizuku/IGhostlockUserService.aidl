package com.agnessu.yakayn.shizuku;

import com.agnessu.yakayn.shizuku.IGhostlockCallback;
import com.agnessu.yakayn.shizuku.IGhostlockStatusCallback;

interface IGhostlockUserService {
    void destroy() = 16777114;

    void runExploit(
        int primaryCpu,
        int consumerCpu,
        boolean safeMode,
        boolean forceAttack,
        in byte[] profileBlob,
        @nullable String debugDir,
        String nativeLibDir,
        IGhostlockCallback callback,
        IGhostlockStatusCallback statusCallback
    ) = 1;

    // Runs a Shark-en exploit runner (libk*.so from the manager's native lib
    // dir) as the shell user and streams its combined output to callback.
    void runShark(
        in String[] cmd,
        in String[] env,
        String dir,
        IGhostlockCallback callback
    ) = 2;
}
