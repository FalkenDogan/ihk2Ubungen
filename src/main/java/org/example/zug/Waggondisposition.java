package org.example.zug;


import java.util.ArrayList;

public class Waggondisposition {

        /**
         * Verilen kriterlere göre bir tren (ArrayList<Waggon>) oluşturur.
         * * @param waggons Mevcut vagonların listesi (Bu listeden silme işlemi yapılacaktır).
         * @param zielbahnhof Oluşturulacak trenin hedef istasyonu.
         * @param gefahrgutklasse Oluşturulacak trenin tehlikeli madde sınıfı.
         * @param maxAnzahl Trendeki maksimum vagon sayısı.
         * @return Yeni oluşturulan trenin listesi.
         */
        public ArrayList<Waggon> zugreihung(ArrayList<Waggon> waggons, String zielbahnhof, int gefahrgutklasse, int maxAnzahl) {

            // Yeni tren listesini oluştur
            ArrayList<Waggon> zug = new ArrayList<>();

            // ---
            // AŞAMA 1: Tam Eşleşenleri ve Öncelikli Olanları Alma (Öncelik sırasına göre)
            // ---

            // 1.1. Öncelik 2 (En Yüksek) vagonları topla
            for (int prioritaet = 2; prioritaet >= 0; prioritaet--) {
                if (zug.size() >= maxAnzahl) break; // Maksimum sayıya ulaşıldıysa döngüden çık

                int i = 0;
                // ArrayList'ten silme işlemi yapıldığı için, i'yi sadece element uygun DEĞİLSE artırırız.
                while (i < waggons.size() && zug.size() < maxAnzahl) {
                    Waggon w = waggons.get(i);

                    if (w.zielbahnhof.equals(zielbahnhof) &&
                            w.gefahrgutklasse == gefahrgutklasse &&
                            w.prioritaet == prioritaet)
                    {
                        // Şartlar uyuyorsa: Trene ekle ve orijinal listeden sil
                        zug.add(w);
                        waggons.remove(i);
                        // i artmaz: Silinenin yerine yeni vagon geldiği için aynı indekse bakmaya devam et
                    } else {
                        // Şartlar uymuyorsa: Sonraki indekse geç
                        i++;
                    }
                }
            }

            // ---
            // AŞAMA 2: Daha Düşük Sınıflarla Doldurma
            // ---

            // Sadece tren dolu değilse VE tren Tehlike Sınıfı 2 DEĞİLSE doldurma yapılır
            if (zug.size() < maxAnzahl && gefahrgutklasse < 2) {

                int i = 0;
                while (i < waggons.size() && zug.size() < maxAnzahl) {
                    Waggon w = waggons.get(i);

                    // Hedef istasyon uyuşmalı VE tehlike sınıfı istenenden düşük olmalı
                    if (w.zielbahnhof.equals(zielbahnhof) && w.gefahrgutklasse < gefahrgutklasse) {

                        boolean uygun = false;

                        // Kural 3.2: Tehlike Sınıfı 1 Trenini Doldurma (Sadece Sınıf 0 vagonlar)
                        if (gefahrgutklasse == 1) {
                            // Sınıf 0 vagonları sadece öncelik 0 ise alınır
                            if (w.gefahrgutklasse == 0 && w.prioritaet == 0) {
                                uygun = true;
                            }
                        }
                        // Kural 3.3: Tehlike Sınıfı 0 Trenini Doldurma
                        else if (gefahrgutklasse == 0) {
                            // Sınıf 0 vagonları öncelik 0 veya 1 ise alınır
                            if (w.gefahrgutklasse == 0 && (w.prioritaet == 0 || w.prioritaet == 1)) {
                                uygun = true;
                            }
                        }

                        if (uygun) {
                            zug.add(w);
                            waggons.remove(i);
                            // i artmaz
                        } else {
                            i++; // Kısıtlamaya uymayan vagonu geç
                        }
                    } else {
                        i++; // İstasyon veya sınıf uygun değil
                    }
                }
            }

            // Oluşturulan tren listesini döndür
            return zug;
        }
    }


