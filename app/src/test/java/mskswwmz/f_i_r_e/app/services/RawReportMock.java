package mskswwmz.f_i_r_e.app.services;

import lombok.experimental.UtilityClass;
import lombok.val;

import java.time.LocalDateTime;
import java.util.ArrayList;

import mskswwmz.f_i_r_e.app.entities.AppRawReport;

@UtilityClass
class RawReportMock {
    public ArrayList<AppRawReport> getMockedRawReports() {
        val rawReports = new ArrayList<AppRawReport>();

        val rawReport1 = new AppRawReport(1, LocalDateTime.of(2025, 1, 1, 17, 45), "Lipowa 60, Grzebienisko", "Wypadek, samochód osobowy uderzył w traktor, 1 poszkodowany");
        val rawReport2 = new AppRawReport(2, LocalDateTime.of(2025, 1, 5, 16, 59), "Topolowa 1A, Grzebienisko", "Pożar gałęzi");
        val rawReport3 = new AppRawReport(3, LocalDateTime.of(2025, 2, 10, 6, 17), "Wierzeja", "Dachowanie auta osobowego");
        val rawReport4 = new AppRawReport(4, LocalDateTime.of(2025, 5, 5, 12, 30), "Country Park, Gaj Wielki", "Pożar warsztatu");
        val rawReport5 = new AppRawReport(5, LocalDateTime.of(2025, 6, 26, 22, 2), "Polna, Duszniki", "Pożar stogu");
        val rawReport6 = new AppRawReport(6, LocalDateTime.of(2024, 1, 2, 16, 27), "Ceradz Dolny, ul. Powstancow Wielkopolskich", "Zalana posesja i skrzynka elektryczna");
        val rawReport7 = new AppRawReport(7, LocalDateTime.of(2024, 1, 16, 16, 1), "os Przy Stawie 3, Ceradz Dolny", "Pożar sadzy");
        val rawReport8 = new AppRawReport(8, LocalDateTime.of(2024, 3, 1, 21, 23), "Pałac Sękowo", "Pożar Pałacu");
        val rawReport9 = new AppRawReport(9, LocalDateTime.of(2024, 3, 17, 16, 42), "Bukowska, Grzebienisko", "Pożar garażu i auta");
        val rawReport10 = new AppRawReport(10, LocalDateTime.of(2024, 6, 25, 19, 0), "Powstańców Wielkopolskich 49, Ceradz Dolny", "Zasłabnięcie");
        val rawReport11 = new AppRawReport(11, LocalDateTime.of(2024, 7, 11, 9, 47), "Grodziszczko 1A", "Drzewo na drodze");
        val rawReport12 = new AppRawReport(12, LocalDateTime.of(2024, 11, 14, 11, 55), "Sportowa 10, Duszniki", "Pożar stolarni");
        val rawReport13 = new AppRawReport(13, LocalDateTime.of(2024, 12, 15, 0, 25), "Ceradz Dolny", "Pożar opon");
        val rawReport14 = new AppRawReport(14, LocalDateTime.of(2024, 12, 18, 20, 52), "Duszniki", "Pożar słomy");
        val rawReport15 = new AppRawReport(15, LocalDateTime.of(2024, 12, 22, 9, 55), "Mieściska", "Pożar sadzy");

        rawReports.add(rawReport1);
        rawReports.add(rawReport2);
        rawReports.add(rawReport3);
        rawReports.add(rawReport4);
        rawReports.add(rawReport5);
        rawReports.add(rawReport6);
        rawReports.add(rawReport7);
        rawReports.add(rawReport8);
        rawReports.add(rawReport9);
        rawReports.add(rawReport10);
        rawReports.add(rawReport11);
        rawReports.add(rawReport12);
        rawReports.add(rawReport13);
        rawReports.add(rawReport14);
        rawReports.add(rawReport15);
        return rawReports;
    }
}