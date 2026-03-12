interface Expr
class Num(val value: Int) : Expr
class Sum(val left:Expr, val right:Expr) : Expr
class Sub(val left:Expr, val right:Expr) : Expr
class Multiply(val left:Expr, val right:Expr) : Expr
class Divide(val left:Expr, val right:Expr) : Expr

fun eval(e:Expr): Double{
    when(e){
        is Num -> return e.value.toDouble()
        is Sum -> return eval(e.right) + eval(e.left)
        is Sub -> return eval(e.left) - eval(e.right)
        is Multiply -> return eval(e.left) * eval(e.right)
        is Divide -> {
            try {
                return eval(e.left) / eval(e.right)
            }catch (e:Exception){
                throw IllegalArgumentException("Division by 0 is not allowed")
            }
        }
        else -> throw IllegalArgumentException("Unknown expression")
    }
}
fun main(){
    println(eval( Sum(Sum(Num(1), Num(2)), Num (4)) ))
    println(eval( Sub(Sub(Num(1), Num(2)), Num (4)) ))
    println(eval( Multiply(Multiply(Num(1), Num(2)), Num (4)) ))
    println(eval( Divide(Divide(Num(1), Num(2)), Num (4)) ))
}