package mskswwmz.f_i_r_e.app.mocks;

import lombok.experimental.UtilityClass;
import lombok.val;
import mskswwmz.f_i_r_e.app.persistence.entities.RawReport;

import java.time.LocalDateTime;
import java.util.ArrayList;

@UtilityClass
public class RawReportMock {
    public ArrayList<RawReport> getMockedRawReports() {
        val rawReports = new ArrayList<RawReport>();

        val rawReport1 = new RawReport(1, LocalDateTime.of(2025, 1, 1, 17, 45), "Lipowa 60, Grzebienisko", "Wypadek, samochód osobowy uderzył w traktor, 1 poszkodowany");
        val rawReport2 = new RawReport(2, LocalDateTime.of(2025, 1, 5, 16, 59), "Topolowa 1A, Grzebienisko", "Pożar gałęzi");
        val rawReport3 = new RawReport(3, LocalDateTime.of(2025, 2, 10, 6, 17), "Wierzeja", "Dachowanie auta osobowego");
        val rawReport4 = new RawReport(4, LocalDateTime.of(2025, 5, 5, 12, 30), "Country Park, Gaj Wielki", "Pożar warsztatu");
        val rawReport5 = new RawReport(5, LocalDateTime.of(2025, 6, 26, 22, 2), "Polna, Duszniki", "Pożar stogu");
        val rawReport6 = new RawReport(6, LocalDateTime.of(2024, 1, 2, 16, 27), "Ceradz Dolny, ul. Powstancow Wielkopolskich", "Zalana posesja i skrzynka elektryczna");
        val rawReport7 = new RawReport(7, LocalDateTime.of(2024, 1, 16, 16, 1), "os Przy Stawie 3, Ceradz Dolny", "Pożar sadzy");
        val rawReport8 = new RawReport(8, LocalDateTime.of(2024, 3, 1, 21, 23), "Pałac Sękowo", "Pożar Pałacu");
        val rawReport9 = new RawReport(9, LocalDateTime.of(2024, 3, 17, 16, 42), "Bukowska, Grzebienisko", "Pożar garażu i auta");
        val rawReport10 = new RawReport(10, LocalDateTime.of(2024, 6, 25, 19, 0), "Powstańców Wielkopolskich 49, Ceradz Dolny", "Zasłabnięcie");
        val rawReport11 = new RawReport(11, LocalDateTime.of(2024, 7, 11, 9, 47), "Grodziszczko 1A", "Drzewo na drodze");
        val rawReport12 = new RawReport(12, LocalDateTime.of(2024, 11, 14, 11, 55), "Sportowa 10, Duszniki", "Pożar stolarni");
        val rawReport13 = new RawReport(13, LocalDateTime.of(2024, 12, 15, 0, 25), "Ceradz Dolny", "Pożar opon");
        val rawReport14 = new RawReport(14, LocalDateTime.of(2024, 12, 18, 20, 52), "Duszniki", "Pożar słomy");
        val rawReport15 = new RawReport(15, LocalDateTime.of(2024, 12, 22, 9, 55), "Mieściska", "Pożar sadzy");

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