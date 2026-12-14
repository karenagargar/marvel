package edu.iesam.marvelapp.features.superheroes.data

import edu.iesam.marvelapp.features.superheroes.data.local.xml.SuperHeroXmlLocalDataSource
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero
import edu.iesam.marvelapp.features.superheroes.domain.SuperHeroRepository

/*
Clase encargada de gestionar la fuente de datos: xml, bbdd, Api, etc
*/

class SuperHeroDataRepository(private val xmlLocalDataSource: SuperHeroXmlLocalDataSource) : SuperHeroRepository {
    override fun getAll(): List<SuperHero> {
        return listOf(
            SuperHero("0","Superman0 ","super-man", "https:/"),
            SuperHero("1","Superman1 ","super-man", "https:/"),
            SuperHero("2","Superman2 ","super-man", "https:/"),
            SuperHero("3","Superman3 ","super-man", "https:/"),
            SuperHero("4","Superman4 ","super-man", "https:/"),
            SuperHero("5","Superman5 ","super-man", "https:/"),
            SuperHero("6","Superman6 ","super-man", "https:/"),
            SuperHero("7","Superman7 ","super-man", "https:/")
        )
//        return xmlLocalDataSource.findAll()
    }

    override fun findById(id: String): SuperHero? {
        return xmlLocalDataSource.findById(id)
    }
}