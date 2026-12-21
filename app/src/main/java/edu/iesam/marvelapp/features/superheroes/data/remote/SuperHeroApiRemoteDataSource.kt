package edu.iesam.marvelapp.features.superheroes.data.remote

import edu.iesam.marvelapp.core.remote.api.ApiClient
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero

class SuperHeroApiRemoteDataSource (private val superHeroApiService: SuperHeroApiService= ApiClient.create(
    SuperHeroApiService::class.java
)) {

    //Hay que añadir Result<> porque así es como vamos a gestionar los errores
    suspend fun getSuperHeroes(): Result<List<SuperHero>>{
        // Opción Lambda, si no tendríamos que usar una función con parámetro safeApiCall(::otraFuncion)
        return ApiClient.safeApiCall {
            superHeroApiService.getSuperHeroes().map {
                it.toDomain()
            }
        }
    }
}