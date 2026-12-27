# cs-enes

Kisisel CloudStream eklenti deposu.

- InternetArchiveProvider: calisan ornek (recloudstream/extensions deposundan alinmistir).
- SablonProvider: yeni eklenti icin iskelet. settings.gradle.kts icindeki disabled listesinde oldugu icin derlenmez.

## Yayinlama
1. GitHub'da bos, public bir `cs-enes` deposu olustur.
2. Bu klasorde:
       git init -b main
       git add .
       git update-index --chmod=+x gradlew
       git commit -m "ilk surum"
       git remote add origin https://github.com/enescebeci/cs-enes.git
       git push -u origin main
3. Actions sekmesinde derlemenin bitmesini bekle.
4. CloudStream > Ayarlar > Eklentiler > Depo ekle:
   https://raw.githubusercontent.com/enescebeci/cs-enes/main/repo.json
