package com.shield.app.ui
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.shield.app.blocklist.*
import com.shield.app.lock.*
import com.shield.app.pin.PinManager
import com.shield.app.stats.StatsRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

enum class Screen{WELCOME,PIN_SETUP,PIN_VERIFY,HOME,LOCK,FOCUS,BLOCKLIST,WHITELIST,STATS,SETTINGS}
class MainViewModel(app:Application):AndroidViewModel(app){private val repo=BlocklistRepository(app);private val settings=SettingsRepository.get(app);private val stats=StatsRepository(app);val pin=PinManager(app);val lock=LockManager(app);private val _screen=MutableStateFlow(if(!pin.hasPin())Screen.WELCOME else Screen.HOME);val screen:StateFlow<Screen> = _screen.asStateFlow();val blocks=repo.blocks.stateIn(viewModelScope,SharingStarted.WhileSubscribed(5000),emptyList());val whites=repo.whitelists.stateIn(viewModelScope,SharingStarted.WhileSubscribed(5000),emptyList());val settingsState=settings.state.stateIn(viewModelScope,SharingStarted.WhileSubscribed(5000),settings.get());val today=stats.today.stateIn(viewModelScope,SharingStarted.WhileSubscribed(5000),0);val week=stats.week.stateIn(viewModelScope,SharingStarted.WhileSubscribed(5000),0);val total=stats.total.stateIn(viewModelScope,SharingStarted.WhileSubscribed(5000),0);val top=stats.top.stateIn(viewModelScope,SharingStarted.WhileSubscribed(5000),emptyList());fun go(s:Screen){_screen.value=s};fun addBlock(p:String)=viewModelScope.launch{if(p.isNotBlank())repo.addBlock(p);BlocklistManager.get(getApplication()).refresh()};fun addWhite(p:String)=viewModelScope.launch{if(p.isNotBlank())repo.addWhitelist(p);BlocklistManager.get(getApplication()).refresh()};fun remove(i:BlocklistItem)=viewModelScope.launch{repo.remove(i);BlocklistManager.get(getApplication()).refresh()};fun setPin(p:String){pin.setPin(p);go(Screen.HOME)};fun startLock(d:Int)=lock.start(d);fun updateSettings(f:(androidx.datastore.preferences.core.MutablePreferences)->Unit)=viewModelScope.launch{settings.update(f)} }
