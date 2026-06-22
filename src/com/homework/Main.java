package com.homework;

public class Main {

    public static void main(String[] args) {
        System.out.println("========== XML 作业演示 ==========");
        System.out.println("JDK: " + System.getProperty("java.version"));
        System.out.println();

        runSafely("练习1", Practice1_CreateStudentScoreXML::run);
        runSafely("练习2", Practice2_ShowPhoneInfo::run);
        runSafely("练习3", Practice3_SavePhoneInfoToFile::run);
        runSafely("练习4", Practice4_AddPhoneFavorite::run);

        System.out.println("\n========== 全部完成 ==========");
    }

    private static void runSafely(String name, ThrowingRunnable r) {
        System.out.println();
        try {
            r.run();
        } catch (Exception e) {
            System.out.println(name + " 出现异常：" + e.getMessage());
            e.printStackTrace(System.out);
        }
    }

    @FunctionalInterface
    private interface ThrowingRunnable {
        void run() throws Exception;
    }
}
