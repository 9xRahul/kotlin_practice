fun main(args:Array<String>){

    print("Case change kotlin in to ${changeCase("KOTLIN")}")
}


fun changeCase(str:String):String{
    var s="";

    for (ch in str) {
        if (ch in 'A'..'Z') {
            s += (ch + 32)
        } else {
            s += ch
        }
    }

    return s;
}