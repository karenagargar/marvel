package edu.iesam.marvelapp

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import edu.iesam.marvelapp.core.serialization.GsonJsonSerializer
import edu.iesam.marvelapp.features.superheroes.data.SuperHeroDataRepository
import edu.iesam.marvelapp.features.superheroes.data.local.xml.SuperHeroXmlLocalDataSource
import edu.iesam.marvelapp.features.superheroes.domain.GetSuperheroesUseCase
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero
import edu.iesam.marvelapp.features.superheroes.presentation.SuperHeroListViewModel

class MainActivity : AppCompatActivity() {

    //    private val viewModel : SuperHeroListViewModel by viewModels () //Cuando tenemos parametros por constructor no podemos hacer byviewmodels
    private lateinit var useCase: GetSuperheroesUseCase

    private val viewModel: SuperHeroListViewModel by viewModels {
        SuperHeroListViewModel.factory(useCase)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        useCase = GetSuperheroesUseCase(
            SuperHeroDataRepository(
                SuperHeroXmlLocalDataSource(
                    this,
                    GsonJsonSerializer.create()
                )
            )
        )
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        Log.d("MainActivity", "OnCreate")
        //guardo los observadores
        initObserver()
        //ejecuto la carga que cambia el observador y ejecuta las cosas del bind
        viewModel.loadSuperheroes()
    }

    private fun initObserver() {
        viewModel.uiState.observe(this) { uiState ->
            bind(uiState)
        }
    }

    //    Se recoge la información del viewModel
    private fun bind(uiState: SuperHeroListViewModel.UiState) {
        renderLoading(uiState.isLoading)
        renderError(uiState.hasError)

        uiState.superheroes?.let { superHeroes ->
            if (superHeroes.isEmpty()) {
                renderEmptySuperHeroList()
            } else {
                renderSuperHeroList(superHeroes)
            }

        }

    }

    private fun renderLoading(isLoading: Boolean) {
        if (isLoading) {
            //show loading
        } else {
            //hideloading
        }
    }

    private fun renderError(hasError: Boolean) {
        if (hasError) {
            //show error view
        } else {
            //hide error view
        }
    }

    private fun renderEmptySuperHeroList() {}
    private fun renderSuperHeroList(superHero: List<SuperHero>) {
    }
}