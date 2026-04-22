🚀 Proje Hakkında

Oyuncu, belirli bir başlangıç canı ile zindana girer. Zindan; canavarlar, tuzaklar, iksirler ve kalkanlar içeren çeşitli odalardan oluşur. Amaç, anahtarı bulup çıkış kapısına en güvenli şekilde ulaşmaktır.

Temel Özellikler:

Nesne Yönelimli Programlama (OOP): Room, Player ve farklı oda tipleri için kalıtım (inheritance) ve polimorfizm (polymorphism) yapısı kullanılmıştır.

Backtracking Algoritması: Tüm olası yolları tarayarak oyuncunun hayatta kaldığı ve en yüksek cana sahip olduğu rotayı belirler.

Dinamik Oyun Mekanikleri:

Shield (Kalkan) Sistemi: Tuzak ve canavar hasarlarını emen aktif kalkan mekanizması.

Envanter: Çıkış için gereken anahtar (Key) takibi.

Healing & Artifacts: Can yenileme ve kalıcı özellikler.

File I/O: Harita verilerini .txt dosyalarından okur ve sonuçları output.txt dosyasına raporlar.

🛠 Kullanılan Teknolojiler

Dil: Java (JDK 8 uyumlu)

Teknikler: Özyineleme (Recursion), Backtracking, File Handling, OOP Design Patterns.


Dosya Yapısı

Main.java: Uygulamanın giriş noktası ve backtracking mantığı.

Player.java: Oyuncu istatistiklerini ve durumunu yöneten sınıf.

Room.java: Soyut oda sınıfı ve alt sınıfları (MonsterRoom, TrapRoom, vb.).

ArtifactRoom.java: Özel eşyaların bulunduğu odalar.



Çalıştırma Talimatları

Projeyi terminal üzerinden paket yapısıyla çalıştırmak için:

Derleme (Compile):

javac -d . b2240356042/*.java


Çalıştırma (Run):

java b2240356042.Main case2.txt


Not: case2.txt yerine kendi oluşturduğunuz harita dosyalarını kullanabilirsiniz.

Çıktı Formatı

Program başarı durumunda output.txt dosyasına şunları yazar:

Sonuç (SUCCESS/FAILURE)

Başlangıç ve Kalan Can

Toplam Adım Sayısı

İzlenen Rota: (row, col, hp) -> (row, col, hp)

Bu proje, Nesne Yönelimli Programlama ve Algoritma dersleri kapsamında geliştirilmiştir.
