package com.wexec.myapplication.halfiyatlari

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class HalViewModel(private val api: HalFiyatApi) : ViewModel() {

    private val _urunler = MutableLiveData<List<HalFiyat>>(emptyList())
    val urunler: LiveData<List<HalFiyat>> = _urunler
    private val _aramaSonucu = MutableLiveData<List<HalFiyat>>(emptyList())
    val aramaSonucu: LiveData<List<HalFiyat>> = _aramaSonucu

    init {
        fetchUrunler()
    }

    private fun fetchUrunler() {
        viewModelScope.launch {
            try {
                val response: HalFiyatResponse = api.getHalFiyatlari().body() ?: return@launch
                _urunler.value = response.HalFiyatListesi
                _aramaSonucu.value = response.HalFiyatListesi
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun ara(query: String) {
        val filtered = _urunler.value?.filter {
            it.MalAdi.contains(query, ignoreCase = true)
        } ?: emptyList()
        _aramaSonucu.value = filtered
    }

    fun filtrele(malTipAdi: String) {
        val filtered = _urunler.value?.filter {
            it.MalTipAdi.equals(malTipAdi, ignoreCase = true)
        } ?: emptyList()
        _aramaSonucu.value = filtered
    }

    fun resetFiltre() {
        _aramaSonucu.value = _urunler.value
    }
}
