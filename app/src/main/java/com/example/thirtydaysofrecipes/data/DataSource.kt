package com.example.thirtydaysofrecipes.data
import com.example.thirtydaysofrecipes.model.Recipe
import com.example.thirtydaysofrecipes.R

class DataSource {
    fun loadRecipes(): List<Recipe> {
        return listOf<Recipe>(
            Recipe(id="1", R.string.day1, R.string.title1, R.string.description1, R.drawable.img1),
            Recipe(id="2", R.string.day2, R.string.title2, R.string.description2, R.drawable.img2),
            Recipe(id="3", R.string.day3, R.string.title3, R.string.description3, R.drawable.img3),
            Recipe(id="4", R.string.day4, R.string.title4, R.string.description4, R.drawable.img4),
            Recipe(id="5", R.string.day5, R.string.title5, R.string.description5, R.drawable.img5),
            Recipe(id="6", R.string.day6, R.string.title6, R.string.description6, R.drawable.img6),
            Recipe(id="7", R.string.day7, R.string.title7, R.string.description7, R.drawable.img7),
            Recipe(id="8", R.string.day8, R.string.title8, R.string.description8, R.drawable.img8),
            Recipe(id="9", R.string.day9, R.string.title9, R.string.description9, R.drawable.img9),
            Recipe(id="10", R.string.day10, R.string.title10, R.string.description10, R.drawable.img10),
            Recipe(id="11", R.string.day11, R.string.title11, R.string.description11, R.drawable.img11),
            Recipe(id="12", R.string.day12, R.string.title12, R.string.description12, R.drawable.img12),
            Recipe(id="13", R.string.day13, R.string.title13, R.string.description13, R.drawable.img13),
            Recipe(id="14", R.string.day14, R.string.title14, R.string.description14, R.drawable.img14),
            Recipe(id="15", R.string.day15, R.string.title15, R.string.description15, R.drawable.img15),
            Recipe(id="16", R.string.day16, R.string.title16, R.string.description16, R.drawable.img16),
            Recipe(id="17", R.string.day17, R.string.title17, R.string.description17, R.drawable.img17),
            Recipe(id="18", R.string.day18, R.string.title18, R.string.description18, R.drawable.img18),
            Recipe(id="19", R.string.day19, R.string.title19, R.string.description19, R.drawable.img19),
            Recipe(id="20", R.string.day20, R.string.title20, R.string.description20, R.drawable.img20),
            Recipe(id="21", R.string.day21, R.string.title21, R.string.description21, R.drawable.img21),
            Recipe(id="22", R.string.day22, R.string.title22, R.string.description22, R.drawable.img22),
            Recipe(id="23", R.string.day23, R.string.title23, R.string.description23, R.drawable.img23),
            Recipe(id="24", R.string.day24, R.string.title24, R.string.description24, R.drawable.img24),
            Recipe(id="25", R.string.day25, R.string.title25, R.string.description25, R.drawable.img25),
            Recipe(id="26", R.string.day26, R.string.title26, R.string.description26, R.drawable.img26),
            Recipe(id="27", R.string.day27, R.string.title27, R.string.description27, R.drawable.img27),
            Recipe(id="28", R.string.day28, R.string.title28, R.string.description28, R.drawable.img28),
            Recipe(id="29", R.string.day29, R.string.title29, R.string.description29, R.drawable.img29),
            Recipe(id="30", R.string.day30, R.string.title30, R.string.description30, R.drawable.img30),
        )
    }
}