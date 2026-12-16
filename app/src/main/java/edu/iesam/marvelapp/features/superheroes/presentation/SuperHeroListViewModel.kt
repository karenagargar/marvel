package edu.iesam.marvelapp.features.superheroes.presentation

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import edu.iesam.marvelapp.core.domain.ErrorApp
import edu.iesam.marvelapp.features.superheroes.domain.GetSuperheroesUseCase
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero
import kotlinx.coroutines.launch

//Pasamos por constructor e caso de uso porque así se puede testear más adelante, si lo hacemos dentro no podríamos
class SuperHeroListViewModel(private val getSuperheroesUseCase: GetSuperheroesUseCase) :
    ViewModel() {
    //hacemos una variable que no sea mutable
    private val _uiState = MutableLiveData<UiState>()
    val uiState: LiveData<UiState> = _uiState
    fun loadSuperheroes() {
        //GlobalScope: No usar. Corutina que no dependa del view model ni del ciclo de vida de la pantalla, es global
        //viewModelScope Se asocia al wiewModel, mueren con la pantalla. viewModelScope.launch ya crea un hilo
        viewModelScope.launch {
            //        1.Mostramos el loading.
            _uiState.value = UiState(isLoading = true)

            //        2.Mostramos Datos
            val resultSuperheroes = getSuperheroesUseCase()
            _uiState.value = UiState(
                superheroes = resultSuperheroes.getOrNull(),
                error = resultSuperheroes.exceptionOrNull() as ErrorApp?

            )

        }
    }

    fun loadSuperhero() {}
    data class UiState(
        val isLoading: Boolean = false,
        val error: ErrorApp? = null,
        val superheroes: List<SuperHero>? = null,
        val superHero: SuperHero? = null
    )

    companion object {
        fun factory(getSuperheroesUseCase: GetSuperheroesUseCase) = viewModelFactory {
            initializer { SuperHeroListViewModel(getSuperheroesUseCase) }
        }
    }
}