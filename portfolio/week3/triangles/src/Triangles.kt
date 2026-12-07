// COMP2850 Portfolio: Week 3
// Functions for working with triangle geometry

import kotlin.math.sqrt

typealias Triangle = Triple<Double,Double,Double>

// Add isValidTriangle() and triangleArea() functions here
fun triangleArea(values:Triangle):Double{
require(isValidTriangle(values))
val(a,b,c) = values
val s = (a+b+c)/2
val Area=sqrt(s*(s-a)*(s-b)*(s-c))
return Area
}

fun isValidTriangle(values:Triangle):Boolean{
val(a,b,c) = values
return a+b>c && a+c>b && b+c>a
}