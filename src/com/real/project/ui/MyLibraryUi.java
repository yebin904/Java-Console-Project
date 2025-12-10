// 📂 MyLibraryUi.java
package com.real.project.ui;

import java.util.Scanner;
/**
 * 회원의 '내 서재' 메뉴 UI를 담당하는 클래스입니다.
 */
public class MyLibraryUi {
    private static Scanner scan = new Scanner(System.in);
    /**
     * '내 서재' 메뉴 화면을 출력하고 사용자의 입력을 받습니다.
     * 대여했던 모든 도서 보기, 현재 대여 중인 도서 보기 옵션을 제공합니다.
     * @return 사용자가 선택한 메뉴 번호 (String)
     */
    public static String MyLibraryScreen() {
        System.out.println();
        System.out.println("""
                ╔═════════════════════════════ 내  서재 ═════════════════════════════╗
                ║                                                                    ║
                ║                  1. 내가 대여했던 모든 도서 보기                   ║
                ║                  2. 현재 대여 중인 도서 (반납/연장)                ║
                ║                                                                    ║
                ║                            0. 이전 메뉴                            ║
                ║                                                                    ║
                ╚════════════════════════════════════════════════════════════════════╝
                """);
        System.out.print(">> 메뉴 선택: ");
        return scan.nextLine();
    }
}

