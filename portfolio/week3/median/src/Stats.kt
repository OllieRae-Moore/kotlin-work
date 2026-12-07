// Task 7.7.1: statistics functions


fun median(fpnumbers: List<Float>): Float{
    var inttotalitems: Int = 0 //total number of items in the list
    val sorfpnumbers=fpnumbers.sorted() // ordered the list in numerical order
    for(i in sorfpnumbers){ // to calculate the size of the list but I realise now i couldve used .size
        inttotalitems += 1}
    require(inttotalitems>0) //this is for the first median test
    var odd : Boolean = false  //different calculations for odd or even 
    if(inttotalitems % 2 == 1){ // odd list mod 2 returns 1
        odd = true
    }       
    if(odd == true){
        val medpos = inttotalitems/2
        val median : Float = sorfpnumbers[medpos]//this works because the list is indexed from 0
        return median
    }
    else{
        val uppmedpos = inttotalitems/2
        val lowmedpos = (inttotalitems/2)-1
        val median : Float = (sorfpnumbers[uppmedpos]+sorfpnumbers[lowmedpos])/2 //average of two middle numebers
        return median
    }
    
     
}
