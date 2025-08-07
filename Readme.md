# AES-XTS Şifreleme Java Projesi

## Proje Hakkında

Bu proje, Java dilinde BouncyCastle kütüphanesi kullanarak AES şifreleme algoritmasının **XTS modu** ile dosya bazlı şifreleme ve çözme işlemi gerçekleştirmektedir. 

---

## AES (Advanced Encryption Standard) Nedir?

AES, blok şifreleme algoritmaları arasında en yaygın ve güvenilir olanıdır. 128-bit blok boyutu ve 128, 192 veya 256-bit anahtar uzunlukları ile yüksek güvenlik sağlar. Günümüzde birçok sistemde veri gizliliği için standart olarak kullanılır.

---

## XTS Modu Nedir?

XTS (XEX-based Tweaked CodeBook mode with ciphertext Stealing), AES için özellikle disk şifrelemede geliştirilmiş bir çalışma modudur. 

### Neden XTS?

- **Veri Bütünlüğü ve Güvenlik:** XTS, her blok veriyi **blok numarası (tweak)** ile beraber şifreler. Bu tweak sayesinde aynı veri bloğu farklı konumlarda farklı şekilde şifrelenir. Böylece sabit veri kalıpları ortaya çıkmaz.
- **Paralel İşlenebilirlik:** Bloklar birbirinden bağımsız olarak şifrelenebilir, bu da performansı artırır.
- **XOR Tabanlı Karıştırma:** XTS, her blok üzerinde tweak ile XOR işlemi yaparak blokları birbirine bağımlı hale getirir; böylece tekrar eden bloklar şifrelenirken güvenlik artar.

### XTS’in Çalışma Prensibi

1. Şifreleme için her blok önce tweak ile XOR edilir.
2. AES algoritması uygulanır.
3. Sonuç tekrar tweak ile XOR edilir.
4. Tweak, genellikle bloğun sıra numarası gibi benzersiz bir değer olup, bir Galois alanında (GF(2^128)) işlem görerek her blok için farklılaştırılır.

Bu yöntem, **bloklar arası veri tekrarını önler** ve disk gibi sabit alanlarda veri sızdırma riskini azaltır.

---

## Proje Özellikleri

- **256-bit AES anahtar kullanımı**
- **128-bit tweak değeri ile blok bazlı şifreleme**
- **Dosya bazlı şifreleme ve çözme (file I/O)**
- **BouncyCastle kütüphanesiyle güçlü ve güvenilir kriptografi**
- **Hata yönetimi ve kaynak yönetimi için try-with-resources kullanımı**

---

## Kullanım

```bash
java -cp .;bcprov-jdk15on-<versiyon>.jar crypto_aes_xts.AESXTSEncryption
