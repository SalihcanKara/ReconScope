ReconScope
OSINT temelli bir parola sızıntı kontrol uygulaması. Bandırma Onyedi Eylül Üniversitesi Mobil Programlama dersi dönem projesi olarak geliştirilmiştir.
Uygulama, kullanıcının girdiği bir parolanın bilinen veri sızıntılarında geçip geçmediğini, parolayı hiçbir zaman olduğu gibi sunucuya göndermeden kontrol eder.
Özellikler

Parolanın bilinen sızıntılarda geçip geçmediğinin kontrolü
Parolanın kaç kez sızdırıldığı bilgisinin gösterilmesi
Yapılan sorguların yerel veri tabanında saklanması
Geçmiş sorguların zaman damgasıyla listelenmesi ve temizlenebilmesi
Sade ve modern arayüz

Ekranlar
EkranGöreviAna ekranKontrol edilecek parolanın girildiği ekranSonuçParolanın sızıntı durumunu ve kaç kez görüldüğünü gösterirGeçmişÖnceki sorguları zaman damgasıyla listelerAyarlarUygulama ve veri kaynağı bilgisi
Kullanılan teknolojiler

Dil / Platform: Java, Android (minSdk 24)
Ağ: Retrofit (REST API çağrıları)
Veri tabanı: Room (yerel SQLite)
Arayüz: Material Components, ViewBinding
Mimari: Activity tabanlı yapı, LiveData ile listelerin otomatik güncellenmesi

Dış servis (API)
Have I Been Pwned — Pwned Passwords API (ücretsiz, anahtar gerektirmez)
Güvenlik yaklaşımı (k-anonymity)
Projenin siber güvenlik açısından en önemli noktası, parolanın korunmasıdır:

Girilen parolanın SHA-1 özeti hesaplanır.
Bu özetin yalnızca ilk 5 hanesi sunucuya gönderilir.
Sunucu, o 5 hane ile başlayan tüm sızmış özetleri geri döner.
Asıl eşleşme kontrolü cihaz üzerinde, çevrimdışı yapılır.

Böylece parola — hatta tam özeti — sunucuya hiçbir zaman ulaşmaz. Bu yönteme k-anonymity denir.
Ayrıca sorgu geçmişine parolanın kendisi kaydedilmez; yalnızca "Parola kontrolü" etiketi ve sonucu saklanır. Sır saklamamak temel bir güvenlik ilkesidir.
Nasıl çalıştırılır

Bu depoyu klonlayın ya da ZIP olarak indirin.
Android Studio ile açın.
Gradle senkronizasyonunun tamamlanmasını bekleyin.
Bir emülatör veya fiziksel cihaz seçip Run ile çalıştırın.


Uygulamanın çalışması için internet izni gereklidir (API çağrısı içindir).

Ödev kriterlerinin karşılanması

 En az 3 farklı ekran → 4 ekran
 Yerel veya bulut tabanlı veri tabanı → Room
 En az bir dış servis / API → Have I Been Pwned
 Modern ve ergonomik arayüz → Material Components
 Okunabilir kod ve açıklama satırları

Geliştirici
Salihcan Kara — github.com/SalihcanKara
