import java.util.ArrayList;
import java.util.List;

public class OpponentScout {
    private String opponentName;
    private String fightStyle;
  private List<Vulnerability> database;


  public OpponentScout(String name,String style){
      this.opponentName=name;
      this.fightStyle=style;
      this.database= new ArrayList<>();


  }
      public void addObserverStrategyReport(){
          System.out.println("\n???? STRATEJİ RAPORU: "+opponentName+"=====");
          System.out.println("Dövüş Stili: "+fightStyle);
          System.out.println("Tespit Edilen Açıklar: ");

          if(database.isEmpty()){
              System.out.println("-Henüz analiz yapılamadı");
          }
          else{
              for(Vulnerability v:database){
                  System.out.println("-> Rakip " + v.getTriggerAction() + " anında " +
                          v.getFlawDescription() + ". Şunu dene: " + v.getRecommendedCounter());
              }
          }
          System.out.println("========================================");
      }



    public void suggestWinningStrategy() {
        System.out.println("\n>>> T-SMART YAPAY ZEKA ÖNERİSİ <<<");

        if (database.isEmpty()) {
            System.out.println("Yeterli veri yok. Lütfen önce gözlem ekleyin.");
            return;
        }

        boolean focusOnHead = false;
        boolean useCounterAttacks = false;

        // Temel döngü ve arama mantığı
        for (Vulnerability v : database) {
            String flaw = v.getFlawDescription().toLowerCase();

            if (flaw.contains("kafa") || flaw.contains("üst seviye")) {
                focusOnHead = true;
            }
            if (v.getTriggerAction().toLowerCase().contains("saldırı")) {
                useCounterAttacks = true;
            }
        }

        // Karar Mekanizması
        if (focusOnHead && useCounterAttacks) {
            System.out.println("STRATEJİ: Rakip saldırırken kafasını açıyor. 'Counter High Kick' odaklı oyna!");
        } else if (focusOnHead) {
            System.out.println("STRATEJİ: Rakibin üst seviye defansı zayıf. Maçı kafaya vuruşlarla bitir!");
        } else {
            System.out.println("STRATEJİ: Dengeli dövüş ve rakibin gardını bozmaya odaklan.");
        }
    }

    // Sektörel Standart: Veri ekleme metodu (Sorumluluk: Listeye güvenli kayıt)
    public void addObservation(Vulnerability v) {
        // 1. Koruma Katmanı (Guard Clause)
        if (v == null) {
            System.err.println("KRİTİK HATA: Boş bir gözlem (null) sisteme eklenemez!");
            return; // Metodu burada kes, aşağıya inme
        }

        // 2. İş Mantığı
        this.database.add(v);

        // 3. Geri Bildirim
        System.out.println("Sistem: Yeni zayıflık başarıyla analiz havuzuna eklendi.");
    }


    // Sektörel Standart: Raporlama Metodu (Sorumluluk: Veriyi görselleştirme)
    public void generateStrategyReport() {
        System.out.println("\n=============================================");
        System.out.println("📊 T-SMART TEKNİK ANALİZ RAPORU");
        System.out.println("Rakip Adı: " + this.opponentName.toUpperCase());
        System.out.println("Dövüş Stili: " + this.fightStyle);
        System.out.println("---------------------------------------------");

        // 1. Boş Liste Kontrolü (Guard Clause)
        if (database.isEmpty()) {
            System.out.println("⚠️ UYARI: Henüz kaydedilmiş bir zayıflık bulunamadı.");
            System.out.println("Lütfen analiz için gözlem ekleyin.");
        } else {
            // 2. Veri Tarama (For-Each Döngüsü)
            int counter = 1;
            for (Vulnerability v : database) {
                System.out.println(counter + ". GÖZLEM:");
                System.out.println("   [Tetikleyici]: " + v.getTriggerAction());
                System.out.println("   [Hata       ]: " + v.getFlawDescription());
                System.out.println("   [Kontra     ]: " + v.getRecommendedCounter());
                System.out.println("---------------------------------------------");
                counter++;
            }
        }
        System.out.println("=============================================\n");
    }




}
