package com.boda.utils;

import java.util.Calendar;

public class Date {
    int year;
    int month;
    int day;
    private static final int[] DAYS_IN_MONTH = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

    public Date() {
        Calendar calendar = Calendar.getInstance();
        this.year = calendar.get(Calendar.YEAR);
        this.month = calendar.get(Calendar.MONTH) + 1;
        this.day = calendar.get(Calendar.DAY_OF_MONTH);
    }

    public Date(int year, int month, int day) {
        if (year <= 0) {
            throw new IllegalArgumentException("year must be greater than 0");
        }
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("month must be between 1 and 12");
        }
        if (day < 1 || day > 31) {
            throw new IllegalArgumentException("day must be between 1 and 31");
        }
        this.year = year;
        this.month = month;
        this.day = day;
    }

    public int getYear() {
        return this.year;
    }

    public int getMonth() {
        return this.month;
    }

    public int getDay() {
        return this.day;
    }

    /***
     * 计算当前日期与指定日期之间的天数差
     * @param year  指定日期的年份
     * @param month 指定日期的月份
     * @param day   指定日期的天数
     * @return      天数差（当前日期 - 指定日期）
     */

    public long between(int year, int month, int day) {
        long days1 = getTotalDays(this.year, this.month, this.day);
        long days2 = getTotalDays(year, month, day);
        return days1 - days2 > 0 ? days1 - days2 : days2 - days1;
    }

    /***
     * 判断当前日期是否在指定日期之后
     * @param year  指定日期的年份
     * @param month 指定日期的月份
     * @param day   指定日期的天数
     * @return      true 如果当前日期在指定日期之后，否则返回false
     */
    public boolean isAfter(int year, int month, int day) {
        if (this.year != year) {
            return this.year > year;
        }
        if (this.month != month) {
            return this.month > month;
        }
        return this.day > day;
    }

    /***
     * 判断当前日期是否在指定日期之前
     * @param year  指定日期的年份
     * @param month 指定日期的月份
     * @param day   指定日期的天数
     * @return      true 如果当前日期在指定日期之前，否则返回false
     */
    public boolean isBefore(int year, int month, int day) {
        if (this.year != year) {
            return this.year < year;
        }
        if (this.month != month) {
            return this.month < month;
        }
        return this.day < day;
    }

    /***
     * 判断当前日期是否为闰年
     * @return      true 如果当前日期为闰年，否则返回false
     */

    public boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
    }

    public boolean isLeapYear() {
        return isLeapYear(this.year);
    }

    private long getTotalDays(int year, int month, int day) {
        long total = 0;

        // 计算完整年份的天数
        for (int i = 1; i < year; i++) {
            total += isLeapYear(i) ? 366 : 365;
        }

        // 计算当前年份中，到指定月份之前的所有天数
        for (int i = 1; i < month; i++) {
            total += DAYS_IN_MONTH[i - 1];
            // 如果是2月，且是闰年，额外加上1天
            if (i == 2 && isLeapYear(year)) {
                total += 1;
            }
        }
        // 加上指定日期的天数
        total += day;
        return total;
    }

    public String toString() {
        // 格式化日期为"yyyy-MM-dd"
        return String.format("%04d-%02d-%02d", this.year, this.month, this.day);
    }
}
