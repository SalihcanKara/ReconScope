# ReconScope

OSINT temelli bir **parola sızıntı kontrol** uygulaması. Bandırma Onyedi Eylül Üniversitesi *Mobil Programlama* dersi dönem projesi olarak geliştirilmiştir.

Uygulama, kullanıcının girdiği bir parolanın bilinen veri sızıntılarında geçip geçmediğini, **parolayı hiçbir zaman olduğu gibi sunucuya göndermeden** kontrol eder.

## Özellikler

- Parolanın bilinen sızıntılarda geçip geçmediğinin kontrolü
- Parolanın kaç kez sızdırıldığı bilgisinin gösterilmesi
- Yapılan sorguların yerel veri tabanında saklanması
- Geçmiş sorguların zaman damgasıyla listelenmesi ve temizlenebilmesi
- Sade ve modern arayüz

## Ekranlar

| Ekran | Görevi |
|-------|--------|
| **Ana ekran** | Kontrol edilecek parolanın girildiği ekran |
| **Sonuç** | Parolanın sızıntı durumunu ve kaç kez görüldüğünü gösterir |
| **Geçmiş** | Önceki sorguları zaman damgasıyla listeler |
| **Ayarlar** | Uygulama ve veri kaynağı bilgisi |

## Kullanılan Teknolojiler

- **Dil / Platform:** Java, Android (minSdk 24)
- **Ağ:** Retrofit + OkHttp (REST API çağrıları)
- **Veri tabanı:** Room (yerel SQLite)
- **Arayüz:** Material Components, ViewBinding
- **Mimari:** Activity tabanlı yapı, LiveData ile listelerin otomatik güncellenmesi

### Dış Servis (API)

[Have I Been Pwned — Pwned Passwords API](https://haveibeenpwned.com/API/v3#PwnedPasswords) (ücretsiz, **anahtar gerektirmez**).

## Güvenlik Yaklaşımı (k-anonymity)

Projenin siber güvenlik açısından en önemli noktası parolanın korunmasıdır. Sorgu akışı şöyle işler:

1. Girilen parolanın **SHA-1 özeti** cihaz üzerinde hesaplanır (`HashUtil.sha1Hex`).
2. Bu 40 karakterlik özet **ilk 5 hane (prefix)** ve **kalan 35 hane (suffix)** olarak ikiye bölünür.
3. Sunucuya yalnızca **ilk 5 hane** gönderilir (`GET /range/{prefix}`).
4. Sunucu, o 5 hane ile başlayan tüm sızmış özetlerin listesini geri döner.
5. Asıl eşleşme kontrolü — kendi suffix'imizin listede olup olmadığı — **cihaz üzerinde, çevrimdışı** yapılır.

Böylece parola, hatta parolanın tam özeti bile, sunucuya hiçbir zaman ulaşmaz. Sunucu yalnızca 5 haneyi görür ve bu 5 hane ile başlayan binlerce olası özet bulunduğundan hangi parolanın sorgulandığını ayırt edemez. Bu yönteme **k-anonymity** denir.

Ayrıca sorgu geçmişine parolanın kendisi **kaydedilmez**; yalnızca `"Parola kontrolü"` etiketi ve sonucu (temiz / sızmış + kaç kez) saklanır. Sır saklamamak temel bir güvenlik ilkesidir.

## Proje Yapısı

```
app/src/main/java/com/salihcan/reconscope/
├── MainActivity.java          # Parola girişi
├── ResultActivity.java        # k-anonymity sorgusu ve sonuç
├── HistoryActivity.java       # Geçmiş sorgular
├── SettingsActivity.java      # Bilgi ekranı
├── HistoryAdapter.java        # Geçmiş listesi RecyclerView adaptörü
├── data/
│   ├── local/                 # Room: AppDatabase, SearchDao, SearchEntity
│   └── remote/                # Retrofit: ApiClient, HibpApi
└── util/
    └── HashUtil.java          # SHA-1 özet yardımcısı
```

## Nasıl Çalıştırılır

1. Bu depoyu klonlayın:
   ```bash
   git clone https://github.com/SalihcanKara/ReconScope.git
   ```
2. Android Studio ile açın.
3. Gradle senkronizasyonunun tamamlanmasını bekleyin.
   > `local.properties` dosyası depoya dahil edilmez; Android Studio SDK yolunu ilk açılışta otomatik oluşturur.
4. Bir emülatör veya fiziksel cihaz seçip **Run** ile çalıştırın.

> Uygulamanın çalışması için **internet izni** gereklidir (API çağrısı içindir).

## Ödev Kriterlerinin Karşılanması

- [x] En az 3 farklı ekran → **4 ekran**
- [x] Yerel veya bulut tabanlı veri tabanı → **Room**
- [x] En az bir dış servis / API → **Have I Been Pwned**
- [x] Modern ve ergonomik arayüz → **Material Components**
- [x] Okunabilir kod ve açıklama satırları

## Geliştirici

**Salihcan Kara** — [github.com/SalihcanKara](https://github.com/SalihcanKara)
