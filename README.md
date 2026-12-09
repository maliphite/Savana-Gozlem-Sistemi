# Savana — Yaban Hayatı ve Doğal Yaşam Alanı Akıllı Su/Kaynak İzleme ve Koruma Sistemi

Bu proje, **Nesne Tabanlı Programlama (NTP)** dersi kapsamında **14. Grup** tarafından **Java** ve **Swing** kullanılarak geliştirilmiş nesne yönelimli (`OOP`) bir masaüstü yönetim uygulamasıdır.

## Proje Ekibi ve Görev Dağılımı

* **202507012031 — Mehmet Ali Tavşan:** Proje Yöneticisi, OOP Mimari, GitHub & LinkedIn
* **202507012081 — Esat Baran Ceviz:** Test & Dokümantasyon
* **202507012108 — Mustafa Emirhan Kaya:** GUI & Algoritmalar
* **202507012148 — Enes Akın:** Sunum & Demo Prova / Akış Doğrulama

## Temel Özellikler

* **Nesne Yönelimli Sınıf Hiyerarşisi:** Soyut `SavanaNoktasi` temel sınıfından türeyen `SulakAlanNoktasi` ve `GozlemIstasyonu` sınıflarıyla kalıtım, kapsülleme ve çok biçimli durum analizi (`durumAnaliziYap`).
* **Çalışma Modları ve Eşik Kuralları:** `NORMAL`, `TASARRUF` ve `ACİL` modlarına göre kritik su doluluk eşikleri, sıcaklık kontrolleri, otomatik ısıtıcı aktivasyonu ve donma riski (`<= 2.0°C`) tespiti.
* **Canlı Su Deposu Grafiği (`Graphics2D`):** Doluluk yüzdesine göre orantılı seviye çizimi, `%25 / %50 / %75` kademe çizgileri, sıcaklık ve donma riski göstergesi.
* **Sensör Simülasyonu ve Toplu Tarama:** Tek bir noktadan sensör verisi çekme, seçili noktayı analiz etme, tüm noktaları toplu tarama ve alarm durumunda saha ekibi yönlendirme.
* **Yeni Nokta Ekleme ve Kalıcı Kayıt (`noktalar.txt`):** `NoktaEkleDiyalog` ile yeni istasyon tanımlama ve `SavanaYoneticisi` üzerinden `noktalar.txt` dosyasına kalıcı kayıt/okuma.
* **Saat Damgalı Sistem Logları:** İşlem geçmişini canlı listeleme ve log kayıtlarını temizleme.

## Paket ve Klasör Yapısı

```text
src/
├── Main.java
├── arayuz/
│   ├── AnaPencere.java
│   └── NoktaEkleDiyalog.java
├── bilesenler/
│   ├── ModernButon.java
│   ├── SuDeposuGorseli.java
│   ├── Tema.java
│   └── YuvarlakPanel.java
├── model/
│   ├── GozlemIstasyonu.java
│   ├── SavanaLog.java
│   ├── SavanaNoktasi.java
│   └── SulakAlanNoktasi.java
└── servis/
    └── SavanaYoneticisi.java
```

## Kurulum ve Çalıştırma

1. Depoyu bilgisayarınıza indirin veya klonlayın:

   ```bash
   git clone <GITHUB_REPO_URL>
   ```
2. Projeyi **IntelliJ IDEA** (veya uyumlu bir Java IDE) ile açın ve JDK sürümünün tanımlı olduğundan emin olun.
3. `src/Main.java` dosyasını açıp `main` metodunu çalıştırın.
4. İlk açılışta proje kök dizininde otomatik olarak `noktalar.txt` oluşturulur ve varsayılan savana noktaları yüklenir.

## Bağlantılar

* **GitHub Repository:** `[GitHub Depo Bağlantısı Eklenecek]`
* **LinkedIn Paylaşımı:** `[LinkedIn Gönderi Bağlantısı Eklenecek]`