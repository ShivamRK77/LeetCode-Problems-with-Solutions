class Solution {
    public String trafficSignal(int timer) {
       //  char Signal = 0;
        if( timer == 0){
            return "Green";
            }else if(timer == 30){
                 return "Orange";
               } else if(  timer > 30 && timer <= 90 ){
                    return "Red";
                }
                
                    return "Invalid";
                   
        
    }
}