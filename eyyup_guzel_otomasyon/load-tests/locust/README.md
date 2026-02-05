# N11.com Search Module Load Test

Bu klasör, n11.com arama modülü için Locust ile yazılmış yük testlerini içerir.

## 📋 Test Senaryoları

### Positive Scenarios ✅

| # | Senaryo | Açıklama |
|---|---------|----------|
| 1 | Valid Keyword Search | Geçerli tek kelime ile arama |
| 2 | Multi-word Search | Çoklu kelime ile arama (örn: "samsung telefon") |
| 3 | Special Characters | Özel karakterli arama (örn: "iphone 15") |
| 6 | Pagination | Arama sonuçlarında sayfalama |
| 7 | Sort/Filter | Sıralama ile arama (fiyat düşükten yükseğe) |

### Negative Scenarios ❌

| # | Senaryo | Açıklama |
|---|---------|----------|
| 4 | Empty Query | Boş arama sorgusu |
| 5 | Very Long Query | 500+ karakter uzunluğunda sorgu |
| - | No Results | Sonuç döndürmeyen arama |
| - | SQL Injection | Güvenlik testi |

## 🛠 Kurulum

### Python Gereksinimleri

```bash
# Python 3.8+ gerekli
python --version

# Virtual environment oluştur (önerilen)
python -m venv venv
source venv/bin/activate  # Linux/Mac
# veya
venv\Scripts\activate     # Windows

# Bağımlılıkları yükle
pip install -r requirements.txt
```

## 🚀 Çalıştırma

### Web UI ile (Önerilen)

```bash
# Locust'u başlat
locust -f locustfile.py --host=https://www.n11.com

# Tarayıcıda aç: http://localhost:8089
# Users: 1, Spawn rate: 1 ayarla ve Start
```

### Komut Satırından (Headless)

```bash
# 1 kullanıcı, 60 saniye
locust -f locustfile.py \
    --host=https://www.n11.com \
    --users=1 \
    --spawn-rate=1 \
    --headless \
    -t 60s

# Sonuçları CSV'ye kaydet
locust -f locustfile.py \
    --host=https://www.n11.com \
    --users=1 \
    --spawn-rate=1 \
    --headless \
    -t 60s \
    --csv=results/n11_search
```

### Belirli Senaryoları Çalıştırma

```bash
# Sadece positive testler
locust -f locustfile.py --host=https://www.n11.com --tags positive

# Sadece negative testler
locust -f locustfile.py --host=https://www.n11.com --tags negative

# Sadece search testleri
locust -f locustfile.py --host=https://www.n11.com --tags search
```

## 📊 Test Sonuçları

### Web UI'da Görüntüleme

1. `http://localhost:8089` adresine git
2. Statistics tab'ında:
   - Request count
   - Response times (avg, min, max, median)
   - Failure rate
   - Requests/second

### CSV Raporları

```bash
# results/ klasöründe:
# - n11_search_stats.csv
# - n11_search_failures.csv
# - n11_search_stats_history.csv
```

## 📈 Beklenen Metrikler

| Metrik | Kabul Edilebilir | Uyarı | Kritik |
|--------|------------------|-------|--------|
| Response Time (avg) | < 500ms | 500-1000ms | > 1000ms |
| Response Time (95th) | < 1000ms | 1000-2000ms | > 2000ms |
| Error Rate | < 1% | 1-5% | > 5% |
| Throughput | > 10 req/s | 5-10 req/s | < 5 req/s |

## 🔧 Konfigürasyon

### locustfile.py'de Değiştirilebilir Parametreler

```python
# Bekleme süresi (saniye)
wait_time = between(1, 3)

# Arama kelimeleri
VALID_KEYWORDS = ["laptop", "telefon", ...]

# Task ağırlıkları (frequency)
@task(3)  # 3x daha sık çalışır
@task(1)  # Normal sıklıkta çalışır
```

## ⚠️ Dikkat Edilecekler

1. **Rate Limiting**: n11.com rate limiting uygulayabilir
2. **Robot Detection**: Çok hızlı istekler engellenebilir
3. **Terms of Service**: Aşırı yük testi TOS'u ihlal edebilir
4. **Production Caution**: Gerçek site üzerinde dikkatli test edin

## 📁 Dosya Yapısı

```
load-tests/locust/
├── locustfile.py      # Ana test dosyası
├── requirements.txt   # Python bağımlılıkları
├── README.md          # Bu dosya
└── results/           # Test sonuçları (oluşturulacak)
```
