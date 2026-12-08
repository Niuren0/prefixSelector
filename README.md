# prefixSelector

**prefixSelector**, Minecraft (Spigot/Paper 1.20+) sunucuları için geliştirilmiş, **LuckPerms** entegrasyonlu bir grup ön eki (prefix) seçme eklentisidir. Oyuncuların sahip oldukları yetki gruplarına ait ön ekleri görsel bir GUI menüsü üzerinden kolayca yönetmelerine ve aktif olarak kullanmalarına olanak tanır.

---

## ✨ Özellikler

- **LuckPerms Entegrasyonu:** Oyuncunun miras aldığı (inherited) grupları ve bu gruplara tanımlı prefix'leri otomatik olarak algılar.
- **Dinamik & Özelleştirilebilir GUI:** TriumphGUI altyapısı ile menü başlığı, satır sayısı, dolgu (filler) eşyaları ve slotları `config.yml` üzerinden tamamen düzenlenebilir.
- **Ağırlık (Weight) Sıralaması:** Oyuncunun grupları LuckPerms grup ağırlıklarına göre yüksekten düşüğe doğru sıralanarak menüde gösterilir.
- **Grup Filtreleme:** `default` gibi seçilmesini istemediğiniz grupları hariç tutma (exclude) listesine ekleyebilirsiniz.
- **Sunucu Bağlamı (Server Context) Desteği:** Seçilen prefix'leri LuckPerms sunucu bağlamına (`server`) uygun şekilde uygular ve diğer grup prefix'lerini pasifleştirir.
- **Hex & Klasik Renk Desteği:** Mesajlarda ve menü öğelerinde `#RRGGBB` formatında Hex renk kodları ve `&` renk kodları desteklenir (opsiyonel olarak PlaceholderAPI desteği içerir).

---

## 📋 Gereksinimler

- **Sunucu Yazılımı:** Spigot / Paper `1.20.4` veya üzeri
- **Java Sürümü:** Java `21`
- **Zorunlu Eklentiler:** [LuckPerms](https://luckperms.net/) (`v5.4+`)
- **Opsiyonel Eklentiler:** [PlaceholderAPI](https://www.spigotmc.org/resources/placeholderapi.6245/)

---

## ⌨️ Komutlar ve Yetkiler

| Komut | Alternatif (Alias) | Açıklama | Yetki | Varsayılan |
| :--- | :--- | :--- | :--- | :--- |
| `/prefix` | `/tag` | Prefix seçim menüsünü açar. | `prefixselector.command.prefix` | Herkes (`true`) |
| `/prefix reload` | `/tag reload` | `config.yml` ve `language.yml` dosyalarını yeniler. | `prefixselector.command.reload` | Yetkililer (`op`) |

---

## ⚙️ Yapılandırma (`config.yml` & `language.yml`)

Eklenti ilk çalıştırıldığında **Okaeri Configs** altyapısı ile `config.yml` ve `language.yml` dosyalarını otomatik oluşturur.

- **`config.yml`:** Menü başlığı, satır sayısı (`rows`), dolgu camlarının aktifliği/slotları, gösterilecek eşya materyali (`NAME_TAG`) ve menüde gizlenecek gruplar (`excluded-groups`) buradan ayarlanır.
- **`language.yml`:** Eklenti ön eki (`{prefix}`) ve tüm komut/hata mesajları bu dosya üzerinden özelleştirilebilir[cite: 2].

---

## 🛠️ Derleme (Build)

Projeyi kaynak koddan Maven ile derlemek için:

```bash
git clone <repo-url>
cd prefixSelector
mvn clean package
