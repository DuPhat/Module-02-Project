package com.codegym.var_const;

public class CodingConvention {
    public static void main(String[] args) {
        // 1. camelCase -> use to declare variable, function (dùng để khai báo biến, hàm)
        String myfullnam = "Du Tấn Phát"; // do not apply camelCase convention
        String myFullName = "Du Tấn Long"; // applied camelCase convention

        // 2. SNAKE_CASE -> use to declare constant  (dùng để khai báo hằng số)
        final int maxSpeedInCity = 40; // do not apply SNAKE_CASE convention
        final int MAX_SPEED_IN_CITY = 40; // applied SNAKE_CASE convention

        // 3. PascalCase -> use to declare a class (dùng để khai báo class)
        // public class CodingConvention{} // just to demo
    }
}
