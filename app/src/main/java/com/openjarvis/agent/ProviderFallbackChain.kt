package com.openjarvis.agent

import android.content.Context
import com.openjarvis.graphify.GraphifyRepository
import com.openjarvis.llm.LLMProvider
import com.openjarvis.llm.UniversalAdapter
import kotlinx.coroutines.flow.MutableStateFlow

class ProviderFallbackChain(private val context: Context) {
    
    private val graphifyRepo = GraphifyRepository(context)
    private val cooldownMap = mutableMapOf<String, Long>()
    private val _notification = MutableStateFlow<String?>(null)
    
    private val prefs = context.getSharedPreferences("jarvis_prefs", Context.MODE_PRIVATE)
    
    private val fallbackOrder: List<String>
        get() = prefs.getString("fallback_order", "Groq,Google Gemini,OpenRouter,Anthropic Claude,OpenAI")
            ?.split(",") ?: emptyList()
    
    suspend fun completeWithFallback(system: String, user: String): Result<String> {
        val providers = fallbackOrder.mapNotNull { name ->
            try {
                val adapter = UniversalAdapter(context)
                val provider = getProvider(name, adapter)
                provider to name
            } catch (e: Exception) {
                null
            }
        }
        
        for ((provider, name) in providers) {
            if (isInCooldown(name)) continue
            
            val result = provider.complete(system, user)
            
            if (result.isSuccess) {
                return result
            }
            
            val errorMsg = result.exceptionOrNull()?.message ?: ""
            
            android.util.Log.w("ProviderFallbackChain", "$name failed: $errorMsg")
            
            if (errorMsg.contains("429")) {
                cooldownMap[name] = System.currentTimeMillis() + 60_000
                _notification.value = "$name istek sınırına ulaştı, sıradaki sağlayıcı deneniyor..."
            }
            
            if (errorMsg.contains("401")) {
                cooldownMap[name] = System.currentTimeMillis() + 3600_000
            }
        }
        
        return Result.failure(Exception("All providers failed or rate limited"))
    }
    
    private fun getProvider(name: String, adapter: UniversalAdapter): LLMProvider {
        return adapter.getActiveProvider()
    }
    
    private fun isInCooldown(name: String): Boolean {
        val cooldownUntil = cooldownMap[name] ?: return false
        return System.currentTimeMillis() < cooldownUntil
    }
    
    fun getNotification() = _notification
}

object JarvisErrorTranslator {
    
    fun translate(error: Throwable, providerName: String?): String {
        return when {
            error.message?.contains("401") == true ->
                "${providerName ?: "Sağlayıcı"} API anahtarını kabul etmedi. Ayarlar'dan anahtarını kontrol et."
            
            error.message?.contains("429") == true ->
                "${providerName ?: "Sağlayıcı"} istek sınırına ulaştı. Sıradaki sağlayıcı deneniyor..."
            
            error.message?.contains("503") == true ->
                "${providerName ?: "Sağlayıcı"} şu an çalışmıyor. Ayarlar'dan başka bir sağlayıcı seç."
            
            error.message?.contains("timeout") == true ->
                "İstek 30 saniyede yanıt alamadı. İnternetin yavaş olabilir."
            
            error.message?.contains("Unable to resolve host") == true ->
                "İnternet bağlantısı yok. Çevrimdışı kullanmak için Ayarlar'dan yerel modele geç."
            
            error is org.json.JSONException ->
                "Yapay zekâ beklenmedik bir yanıt verdi. Daha net talimatlarla yeniden deneniyor..."
            
            error.message?.contains("SecurityException") == true ->
                "İzin reddedildi. Erişilebilirlik hizmetinin hâlâ açık olduğunu kontrol et."
            
            error.message?.contains("NullPointerException") == true ->
                "Ekran beklenmedik şekilde değişti. Toparlanmaya çalışılıyor..."
            
            else -> "Bir şeyler ters gitti: ${error.message?.take(100) ?: "Bilinmeyen hata"}"
        }
    }
}