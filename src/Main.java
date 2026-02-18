public class Main {
    public static void main(String[] args) {


        OpponentScout scout = new OpponentScout("Lee sang-Dae","Counter-Attacker");


        System.out.println(">>> T-SMART SCOUTING BAŞLADI <<<");


        scout.addObservation(new Vulnerability(
                "Dollyo Chagi atarken",
                "Sağ gardını (kafasını) tamamen açıyor",
                "Sol High Kick (Üst Seviye Tekme)"
        ));

        scout.addObservation(new Vulnerability(
                "Sürekli saldırı halindeyken",
                "Dengesi arkaya kayıyor",
                "Dwit Chagi (Döner Tekme)"
        ));


        scout.generateStrategyReport();

        scout.generateStrategyReport();

        System.out.println("\n>>> ANALİZ TAMAMLANDI. MAÇI KAZANMAYA HAZIRSIN! <<<");




    }
}