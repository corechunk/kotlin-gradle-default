class person (var name:String?,var age:Int?) {
	init{
		println("the name is assigned to be $name")
		println("$name's age is assigned to be $age")
	}
	fun info(){
		println("The name is $name")
		println("$name's age is $age")
	}
	fun ageVerify(){
		if (this.age!! < 18){
			println("$name is under age !!")
		}else{
			println("$name is okey to drink :) ")
		}
	}
}


fun main(){
	var a = person("rihana", 12);
	var b = person("rita ora", 18);
	a.info()
	a.ageVerify()
	println("------------")
	b.info()
	b.ageVerify()
}