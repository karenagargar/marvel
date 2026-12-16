package edu.iesam.marvelapp

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import edu.iesam.marvelapp.core.domain.ErrorApp
import edu.iesam.marvelapp.core.serialization.GsonJsonSerializer
import edu.iesam.marvelapp.features.superheroes.data.SuperHeroDataRepository
import edu.iesam.marvelapp.features.superheroes.data.local.xml.SuperHeroXmlLocalDataSource
import edu.iesam.marvelapp.features.superheroes.data.remote.SuperHeroApiRemoteDataSource
import edu.iesam.marvelapp.features.superheroes.domain.GetSuperheroesUseCase
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero
import edu.iesam.marvelapp.features.superheroes.presentation.SuperHeroListViewModel
import edu.iesam.marvelapp.features.superheroes.presentation.adapter.SuperHeroAdapter

class MainActivity : AppCompatActivity() {

    //    private val viewModel : SuperHeroListViewModel by viewModels () //Cuando tenemos parametros por constructor no podemos hacer byviewmodels
    private lateinit var useCase: GetSuperheroesUseCase

    private val viewModel: SuperHeroListViewModel by viewModels {
        SuperHeroListViewModel.factory(useCase)
    }

    //Para el recycler view: inicializamos
    private val adapterSuperHero= SuperHeroAdapter()
    private lateinit var rvSuperHeroes: RecyclerView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        useCase = GetSuperheroesUseCase(
            SuperHeroDataRepository(
                SuperHeroXmlLocalDataSource(
                    this,
                    GsonJsonSerializer.create()
                ), SuperHeroApiRemoteDataSource()
            )
        )
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        Log.d("MainActivity", "OnCreate")
        initView()
        //guardo los observadores
        initObserver()
        //ejecuto la carga que cambia el observador y ejecuta las cosas del bind
        viewModel.loadSuperheroes()

        val errorApp: ErrorApp = ErrorApp.LocalData

    }

    private fun initView() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)){v,insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //Recyclerview -> 1 recojo la vista, 2 cómo se pintan, 3 qué adapter usamos
        rvSuperHeroes = findViewById<RecyclerView>(R.id.superhero_list)
        rvSuperHeroes.layoutManager = LinearLayoutManager(this)
        rvSuperHeroes.adapter= adapterSuperHero
    }


    private fun initObserver() {
        viewModel.uiState.observe(this) { uiState ->
            bind(uiState)
        }
    }

    //    Se recoge la información del viewModel
    private fun bind(uiState: SuperHeroListViewModel.UiState) {
        renderLoading(uiState.isLoading)
        renderError(uiState.error)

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

    private fun renderError(errorApp: ErrorApp?) {
        errorApp?.let {
            when(it){
                ErrorApp.LocalData-> TODO()
                ErrorApp.RemoteData-> TODO()
                ErrorApp.Internet -> TODO()
                ErrorApp.Unknown -> TODO()
            }
        }

    }

    private fun renderEmptySuperHeroList() {}
    private fun renderSuperHeroList(superHeroes: List<SuperHero>) {
        this.adapterSuperHero.submitList(superHeroes)
    }
}