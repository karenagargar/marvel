package edu.iesam.marvelapp.features.superheroes.domain

class GetSuperheroesUseCase (private val superHeroRepository: SuperHeroRepository) {
    suspend operator fun invoke() : List<SuperHero>{
        return superHeroRepository.getAll()
    }
}