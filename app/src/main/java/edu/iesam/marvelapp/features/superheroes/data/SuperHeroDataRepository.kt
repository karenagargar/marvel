package edu.iesam.marvelapp.features.superheroes.data

import edu.iesam.marvelapp.features.superheroes.data.local.xml.SuperHeroXmlLocalDataSource
import edu.iesam.marvelapp.features.superheroes.data.remote.SuperHeroApiRemoteDataSource
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero
import edu.iesam.marvelapp.features.superheroes.domain.SuperHeroRepository

/*
Clase encargada de gestionar la fuente de datos: xml, bbdd, Api, etc
*/

class SuperHeroDataRepository(private val xmlLocalDataSource: SuperHeroXmlLocalDataSource, val apiRemoteDataSource: SuperHeroApiRemoteDataSource) : SuperHeroRepository {
//    override fun getAll(): List<SuperHero> {
//        return listOf(
//            SuperHero("0","Superman0 ","super-man", "https://www.superherodb.com/pictures2/portraits/10/100/10441.jpg",""),
//            SuperHero("1","Superman1 ","super-man", "https://www.superherodb.com/pictures2/portraits/10/100/10441.jpg",""),
//            SuperHero("2","Superman2 ","super-man", "https://www.superherodb.com/pictures2/portraits/10/100/10441.jpg",""),
//            SuperHero("3","Superman3 ","super-man", "https://www.superherodb.com/pictures2/portraits/10/100/10441.jpg",""),
//            SuperHero("4","Superman4 ","super-man", "https://www.superherodb.com/pictures2/portraits/10/100/10441.jpg",""),
//            SuperHero("5","Superman5 ","super-man", "https://www.superherodb.com/pictures2/portraits/10/100/10441.jpg",""),
//            SuperHero("6","Superman6 ","super-man", "https://www.superherodb.com/pictures2/portraits/10/100/10441.jpg",""),
//            SuperHero("7","Superman7 ","super-man", "https://www.superherodb.com/pictures2/portraits/10/100/10441.jpg","")
//        )
////        return xmlLocalDataSource.findAll()
//    }
    override suspend fun getAll(): Result<List<SuperHero>> {
        return apiRemoteDataSource.getSuperHeroes()
    }

    override fun findById(id: String): SuperHero? {
        return xmlLocalDataSource.findById(id)
    }
}