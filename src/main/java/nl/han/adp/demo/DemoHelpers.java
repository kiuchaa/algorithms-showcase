package nl.han.adp.demo;

final class DemoHelpers {

    private static volatile long sink;

    private DemoHelpers() {
    }

    // gebruikt om een kop mooi te renderen in de console
    static void kop(String titel) {
        System.out.println("\n=== " + titel + " ===");
    }

    // 2x opwarmen, dan 5 metingen en de middelste (mediaan): uitschieters tellen niet mee
    static double time(Runnable r) {
        r.run();
        r.run();
        double[] metingen = new double[5];
        for (int i = 0; i < metingen.length; i++) {
            long start = System.nanoTime();
            r.run();
            metingen[i] = (System.nanoTime() - start) / 1_000_000.0;
        }
        java.util.Arrays.sort(metingen);
        return metingen[metingen.length / 2];
    }

    static void vergelijk(String naamA, double a, String naamB, double b) {
        double max = Math.max(a, b);
        System.out.printf("%-18s %10.3f ms  %s%n", naamA, a, balk(a, max));
        System.out.printf("%-18s %10.3f ms  %s%n", naamB, b, balk(b, max));
    }

    private static String balk(double waarde, double max) {
        int lengte = Math.max(1, (int) Math.round(waarde / max * 40));
        return "█".repeat(lengte);
    }

    static void sink(long v) {
        sink += v;
    }
}
