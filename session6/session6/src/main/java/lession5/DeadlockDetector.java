package lession5;


import java.lang.management.*;

class DeadlockDetector implements Runnable {

    @Override
    public void run() {

        ThreadMXBean bean = ManagementFactory.getThreadMXBean();

        long[] threadIds = bean.findDeadlockedThreads();

        System.out.println("Đang quét deadlock...");

        if (threadIds == null) {

            System.out.println("Không phát hiện deadlock.");
        } else {

            System.out.println("PHÁT HIỆN DEADLOCK!");

            ThreadInfo[] infos = bean.getThreadInfo(threadIds);

            for (ThreadInfo info : infos) {

                System.out.println(info.getThreadName());
            }
        }
    }
}