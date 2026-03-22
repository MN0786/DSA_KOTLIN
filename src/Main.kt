import java.awt.Shape

// SINGLETON OBJECT (OBJECT KEYWORD) Direct Calling method


//
//fun main() {

//    val classes = mutableListOf<String>("Physics " , "Math" , "English" , "Chemistry" , "Hindi")
//    classes[0] = "Art"
//
//
//    classes.forEach {
//        classes ->
//        println(classes)
//    }


//
//val areaRectangle = Parameter.calculateAreaRectangle(
//    12F ,
//    13F
//)
//
//
//
//    val areaSquare1  = Parameter.calculateAreaSquare(
//        side = 12F
//    )
//    val areaSquare2  = Parameter.calculateAreaSquare(
//        side = 12F
//    )
//    println("Area square1: $areaSquare1")
//    println("Area square2: $areaSquare2")
//    println("The area of rectangle is $areaRectangle")



//    printAgeType(AgeType.SENIOR)
//    println(printShapeArea(ShapeType.Circle(12f)))
//    println(printShapeArea(ShapeType.Square(12f)))
//    println(printShapeArea(ShapeType.Rectangle(12f, 12f)))

//}
//object Parameter{
//
//    fun calculateAreaRectangle(
//        length : Float,
//        breadth : Float
//    ):Float{
//        return length.times(breadth)
//
//    }
//    fun calculateAreaSquare(side : Float) : Float{
//        return side.times(side)
//
//    }
//
//}
enum class AgeType{

    MINOR,
    ADULT,
    SENIOR
}
sealed class ShapeType{
    data class Circle(val radius : Float):ShapeType()
    data class Rectangle(val width : Float , val height : Float): ShapeType()
    data class Square(val side : Float): ShapeType()
}
fun printShapeArea(shapeType: ShapeType):Float{
  return  when(shapeType){
        is ShapeType.Circle-> Math.PI.toFloat()*shapeType.radius
        is ShapeType.Rectangle-> shapeType.height.times(shapeType.height)
        is ShapeType.Square -> shapeType.side.times(shapeType.side)
    }

}
fun printAgeType(ageType : AgeType){
   when(ageType){
        AgeType.MINOR-> println("Min Age")
        AgeType.ADULT ->println("Adult Person")
        AgeType.SENIOR -> println("Senior Person")
    }


}


//
//fun fun1(n:Int):Int{
//    var m = 0
//    for(i in 0..<n){
//        for(j in 0..<n){
//            m += 1
//        }
//    }
//
//    return m
//
//
//}



// DSA IN KOTLIN LEETCODE #1



//
//    fun twoSum(nums  : IntArray, targetSum: Int) : List<Int>{
//        val n = nums.size
//        for(i in 0 until n){
//            for(j  in i+1 until n){
//                if(nums[i] + nums[j]  == targetSum){
//                    return listOf(nums[i], nums[j])
//                }
//            }
//        }
//        return listOf()
//    }

//    fun main(){
//        val nums = intArrayOf(1,2,3,4,5)
//        val target = 5
//        val solution = twoSum(nums  , target)
//        println(solution)
//    }




// DSA IN KOTLIN LEETCODE #2



//fun checkPalindrome(x:Int):Boolean{
//    val actualNumber = x.toString()
//    val reversedNumber = actualNumber.reversed()
//    if(actualNumber == reversedNumber){
//        return true
//
//    }
//    return false
//
//
//}
//fun main(){
//    println(checkPalindrome(4112))
//}



// DSA IN KOTLIN LEETCODE #3

//fun romanConverter(s: String):Int{
//val romanValues = mapOf(
//    'I' to 1,
//    'V' to 5,
//    'X' to 10,
//    'L' to 50,
//    'C' to 100,
//    'D' to 500,
//    'M' to 1000
//
//)
//    var result = 0
//    var previousValue = 0
//
//for(i in s.reversed()){
//    val currentValue = romanValues[i] ?: 0
//    if(currentValue < previousValue){
//        result -= currentValue
//
//    }
//    else{
//        result += currentValue
//    }
//    previousValue = currentValue
//
//}
//
//return result
//
//
//}
//fun main(){
//    println(romanConverter("CL"))
//}


// DSA IN KOTLIN LEETCODE #4

//fun largestCommonPrefix(value : Array<String>):String{
//    var prefix = value[0]
//    for(i in 1 until value.size){
//        while(!value[i].startsWith(prefix)){
//            prefix = prefix.dropLast(1)
//            if(prefix.isEmpty()) return ""
//        }
//    }
//    return prefix
//}
//fun main(){
//    println(largestCommonPrefix(arrayOf("mahendra" ,"mahesh", "manisha" )))
//}

