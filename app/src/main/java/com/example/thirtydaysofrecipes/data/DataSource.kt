package com.example.thirtydaysofrecipes.data
import com.example.thirtydaysofrecipes.model.Recipe
import com.example.thirtydaysofrecipes.R

class DataSource {
    fun loadRecipes(): List<Recipe> {
        return listOf<Recipe>(
            Recipe(R.string.day1, R.string.title1, R.string.description1, R.drawable.img1),
            Recipe(R.string.day2, R.string.title2, R.string.description2, R.drawable.img2),
            Recipe(R.string.day3, R.string.title3, R.string.description3, R.drawable.img3),
            Recipe(R.string.day4, R.string.title4, R.string.description4, R.drawable.img4),
            Recipe(R.string.day5, R.string.title5, R.string.description5, R.drawable.img5),
            Recipe(R.string.day6, R.string.title6, R.string.description6, R.drawable.img6),
            Recipe(R.string.day7, R.string.title7, R.string.description7, R.drawable.img7),
            Recipe(R.string.day8, R.string.title8, R.string.description8, R.drawable.img8),
            Recipe(R.string.day9, R.string.title9, R.string.description9, R.drawable.img9),
            Recipe(R.string.day10, R.string.title10, R.string.description10, R.drawable.img10),
            Recipe(R.string.day11, R.string.title11, R.string.description11, R.drawable.img11),
            Recipe(R.string.day12, R.string.title12, R.string.description12, R.drawable.img12),
            Recipe(R.string.day13, R.string.title13, R.string.description13, R.drawable.img13),
            Recipe(R.string.day14, R.string.title14, R.string.description14, R.drawable.img14),
            Recipe(R.string.day15, R.string.title15, R.string.description15, R.drawable.img15),
            Recipe(R.string.day16, R.string.title16, R.string.description16, R.drawable.img16),
            Recipe(R.string.day17, R.string.title17, R.string.description17, R.drawable.img17),
            Recipe(R.string.day18, R.string.title18, R.string.description18, R.drawable.img18),
            Recipe(R.string.day19, R.string.title19, R.string.description19, R.drawable.img19),
            Recipe(R.string.day20, R.string.title20, R.string.description20, R.drawable.img20),
            Recipe(R.string.day21, R.string.title21, R.string.description21, R.drawable.img21),
            Recipe(R.string.day22, R.string.title22, R.string.description22, R.drawable.img22),
            Recipe(R.string.day23, R.string.title23, R.string.description23, R.drawable.img23),
            Recipe(R.string.day24, R.string.title24, R.string.description24, R.drawable.img24),
            Recipe(R.string.day25, R.string.title25, R.string.description25, R.drawable.img25),
            Recipe(R.string.day26, R.string.title26, R.string.description26, R.drawable.img26),
            Recipe(R.string.day27, R.string.title27, R.string.description27, R.drawable.img27),
            Recipe(R.string.day28, R.string.title28, R.string.description28, R.drawable.img28),
            Recipe(R.string.day29, R.string.title29, R.string.description29, R.drawable.img29),
            Recipe(R.string.day30, R.string.title30, R.string.description30, R.drawable.img30),
        )
    }
}