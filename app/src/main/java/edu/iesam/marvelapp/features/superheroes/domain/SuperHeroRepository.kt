package edu.iesam.marvelapp.features.superheroes.domain

interface SuperHeroRepository {
    suspend fun getAll(): Result<List<SuperHero>>
    fun findById(id: String): edu.iesam.marvelapp.features.superheroes.domain.SuperHero?
}