# ImmersiveFX (adım 1 + uzak harita yaması + adım 2 birleşik)

Fabric 1.21.1 | Java 21 | Cloth Config + Satin (Jar-in-Jar) | Derleme: GitHub Actions (.github/workflows/build.yml)

Düşük = renk tonlaması | Orta = + SSAO | Yüksek = + dinamik gölge haritası + ışık huzmeleri
Ayarlar: Mod Menu veya O tuşu.

## Hata ayıklama anahtarları
- Menüden "Dinamik gölgeler" kapatılabilir (kalite Yüksek kalsa bile).
- Gölge Mixin'ini tamamen devre dışı bırakmak için fabric.mod.json'dan "immersivefx-shadows.mixins.json" girdisini sil.
- Uzak harita siyah alan testi: kaliteyi Düşük'e al; siyahlık gidiyorsa SSAO, gitmiyorsa başka bir sebep.
- SSAO mesafe sınırı: shaders/program/ssao.fsh içinde AO_FADE_START / AO_MAX_DIST.

## Bilinen sınırlar
- Sodium yüklüyse gölge geçişi otomatik kapanır. Yalnızca arazi gölge düşürür.
- Mobil için: gölge çözünürlüğü 512, yenileme aralığı 3-4, mesafe 32-48.
