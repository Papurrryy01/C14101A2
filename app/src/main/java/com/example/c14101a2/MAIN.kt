package com.example.c14101a2

fun main () {
    val schoolName = "SDGKU"
    var myAge = 20

    println(schoolName)
    println(myAge)

    myAge = 32
    println(myAge)

    //CHALLENGE 1 Session 2
    val country = "Cuba"
    var currentCourse = 101

    println(country)
    println(currentCourse)

    val birthYear = 2002
    var favoriteFood = "Tacos Al Pastor"

    println(birthYear)
    print(favoriteFood)

    favoriteFood = "Lobster"
    print(favoriteFood)

    println("======================")
    println("====== DATA TYPES ======")
    // THIS IS A STRING
    val city = "San Diego"
    //THIS IS AN INT
    val steps = 2345
    // THIS IS A BOOLEAN
    val isVerified = true
    //THIS IS A FLOAT
    val productPrice = 19.99f
    //THIS IS A DOUBLE
    val rating = 3.4

    println(city)
    println(steps)
    println(isVerified)
    println(productPrice)
    println(rating)

    //THIS IS A LIST
    val groceries: List<String> = listOf("Milk", "Eggs", "Juice", "Apples")
    println(groceries)
    println(groceries[0])

    //CHALLENGE 2 SESSION 2
    println("======================")
    println("====== DATA TYPES ======")
    val name = "Carlos"
    val cohort = 14
    val isStudent = false
    val height = 5.8
    var favoriteApps: List<String> = listOf("Youtube", "Instagram", "Netflix")

    println(name)
    println(cohort)
    println(isStudent)
    println(height)
    println(favoriteApps)

    println("======================")
    println("====== STRING TEMPLATES ======")
    println("My name is $name")
    println("I'm $myAge years old")

    // CHALLENGE 3 SESSION 2
    val favoriteSport = "F1"
    val dogs = 1
    val myDogs: List<String> = listOf("Wall-E", "Chappie", "Max")
    val chappieAge = 2

    println("======================")
    println("====== CHALLENGE 3 ======")
    println("My favorite sport is $favoriteSport.")
    println("I have $dogs dogs and their names are: $myDogs")
    println("My oldest dog is ${myDogs[1]}, he is $chappieAge years old.")

    println("======================")
    println("====== CONTROL STRUCTURES ======")

    // IF-ELSE STATEMENT
    println("IF-ELSE EXAMPLE:")
    if (myAge >= 21) {
        println("Adult")
    } else {
        println("Minor")
    }

    // WHEN EXAMPLE
    println("WHEN EXAMPLE:")
    val grade = "A"
    when (grade) {
        "A" -> println("Excellent")
        "B" -> println("Good")
        "C" -> println("Average")
        else -> println("Keep improving")
    }

    // FOR LOOP EXAMPLE
    println("FOR LOOP EXAMPLE:")
    for (i in 1..5) {
        println("Number: $i")
    }

    // LOOP THROUGH A LIST
    for (item in groceries) {
        println(item)
    }

    // CHALLENGE 4 SESSION 2
    println("======================")
    println("====== CHALLENGE 4 ======")

    // 1. CHECK IF A NUMBER IS POSITIVE OR NEGATIVE
    val number1 = -5
    val number2 = 18

    if (number1 >= 0) {
        println("The number is positive")
    } else {
        println("The number is negative")
    }

    println("Number: $number2")
    if (number2 >= 0) {
        println("The number is positive")
    } else {
        println("The number is negative")
    }

    // 2. PRINT NUMBERS FROM 1 TO 10
    println("Numbers from 1 to 10:")
    for (i in 1..10) {
        println(i)
    }

    // 3. LOOP THROUGH A LIST OF SUBJECTS
    val subjects = listOf("Kotlin", "Jetpack Compose", "UX/UI", "Databases", "Django")
    println("Subjects:")
    for (subject in subjects) {
        println(subject)
    }

    // CHALLENGE 5 SESSION 2
    println("======================")
    println("====== CHALLENGE 5 ======")
    val gpa = 2.7

    // PASS / FAIL
    if (gpa >= 2.0) {
        println("Pass")
    } else {
        println("Fail")
    }

    // GRADE CLASSIFICATION
    when {
        gpa >= 3.5 -> println("Grade: A")
        gpa >= 3.0 -> println("Grade: B")
        gpa >= 2.5 -> println("Grade: C")
        gpa >= 2.0 -> println("Grade: D")
        else -> println("Grade: F")
    }

}