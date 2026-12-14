package com.openjarvis.ui.prompts

object PromptLibrary {
    
    data class PromptCategory(
        val name: String,
        val prompts: List<ExamplePrompt>
    )
    
    data class ExamplePrompt(
        val text: String,
        val isFavorite: Boolean = false
    )
    
    val categories = listOf(
        PromptCategory("Sosyal Medya", listOf(
            ExamplePrompt("Galerimden bir fotoğrafı [açıklama] yazısıyla Instagram'a paylaş"),
            ExamplePrompt("Konumumu WhatsApp durumumda paylaş"),
            ExamplePrompt("Instagram gönderimdeki son yorumu yanıtla"),
            ExamplePrompt("[metin] yazan bir tweet at"),
            ExamplePrompt("[şarkı] ile bir reels hazırla ve hikâyede paylaş")
        )),
        
        PromptCategory("İletişim", listOf(
            ExamplePrompt("[kişi]'yi WhatsApp'tan ara"),
            ExamplePrompt("[kişi] açmazsa [mesaj] diyen bir sesli mesaj gönder"),
            ExamplePrompt("Okunmamış tüm WhatsApp mesajlarına otomatik yanıt gönder"),
            ExamplePrompt("[kişi]'den gelen son mesajı [diğer kişi]'ye ilet"),
            ExamplePrompt("[kişi]'ye [saat]'te gidecek bir mesaj planla")
        )),
        
        PromptCategory("Verimlilik", listOf(
            ExamplePrompt("Ekran görüntüsü al, kırp ve [kişi]'ye gönder"),
            ExamplePrompt("E-postayı aç, [gönderen]'den gelen son mesajı bul ve özetle"),
            ExamplePrompt("Bugünün yapılacaklar listesiyle bir not oluştur"),
            ExamplePrompt("3 alarm kur: 07.00, 08.00 ve 08.30"),
            ExamplePrompt("[etkinlik]'i [tarih] için takvime ekle")
        )),
        
        PromptCategory("Yapay Zekâ Görevleri", listOf(
            ExamplePrompt("Gemini'yi aç ve profesyonel bir özgeçmiş yazısı iste"),
            ExamplePrompt("Bir yazının fotoğrafını çek, metni çıkar ve İngilizceye çevir"),
            ExamplePrompt("İndirilenler'deki özgeçmişimi ChatGPT'ye incelet"),
            ExamplePrompt("Perplexity'yi aç ve [konu] hakkında araştırma yap"),
            ExamplePrompt("Bu makaleyi Claude ile özetle")
        )),
        
        PromptCategory("Cihaz Kontrolü", listOf(
            ExamplePrompt("Wi-Fi'yi kapat, hotspot'u aç"),
            ExamplePrompt("Parlaklığı %30'a indir, Rahatsız Etmeyin'i aç"),
            ExamplePrompt("Tüm sosyal medya uygulamalarının önbelleğini temizle"),
            ExamplePrompt("Bu haftaki ekran görüntülerini bul, bulanık olanları sil"),
            ExamplePrompt("Bluetooth'u yeniden başlat ve son cihaza bağlan")
        )),
        
        PromptCategory("Yaratıcı", listOf(
            ExamplePrompt("30 saniyelik bir sesli not kaydet"),
            ExamplePrompt("İnternette [yemek] tarifi bul ve notlara kaydet"),
            ExamplePrompt("İşaret kutulu basit bir yapılacaklar uygulaması yap"),
            ExamplePrompt("Bu görseldeki yazıyı OCR ile çıkar"),
            ExamplePrompt("Son 5 fotoğraftan bir kolaj yap")
        ))
    )
    
    fun getAllPrompts(): List<ExamplePrompt> = categories.flatMap { it.prompts }
    
    fun search(query: String): List<ExamplePrompt> {
        val q = query.lowercase()
        return getAllPrompts().filter { it.text.lowercase().contains(q) }
    }
}