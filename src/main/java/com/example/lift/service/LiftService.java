package com.example.lift.service;
import org.springframework.stereotype.Service;
import com.example.lift.model.Lift;

@Service
public class LiftService {
    private final Lift lift = new Lift();
    public Lift whichFloorIsLift() {
        return lift;
    }

    public String moveUp(){
        if (lift.getFloor()>=10){
            lift.setMoving(false);
            return "you are already on top floor.";
        }

        lift.setFloor(lift.getFloor()+1);
        lift.setDirection("Up");
        lift.setMoving(true);

        return "Lift is going up .\n Approaching Floor: " +lift.getFloor();
    }

    public String moveDown(){
        if (lift.getFloor()<=0){
            return "you are already on ground floor." ;
        }

        lift.setFloor(lift.getFloor()-1);
        lift.setDirection("Down");

        lift.setMoving(true);
        return "Lift is going down.\n Approaching Floor: " +lift.getFloor();
    }
    public String callLift(int targetedFloor){
     if (targetedFloor<0 || targetedFloor>10 ){
         return "invalid floor press between 0-10.";
     }
     lift.setTargetedFloor(targetedFloor);
      if (targetedFloor == lift.getFloor()){
          lift.setMoving(false);
          lift.setDirection("Not Moving");
          return "lift is currently on your floor";
      }
      if (targetedFloor<lift.getFloor()){
          lift.setDirection("Down");
          //return "lift is approaching to your floor. \n Current Floor: "+whichFloorIsLift().getFloor()+"\n Coming to your floor: " + whichFloorIsLift().getTargetedFloor();
      }else {
          lift.setDirection("up");
         // return "lift is approaching to your floor. \n Current Floor: "+whichFloorIsLift().getFloor()+"\n Coming to your floor: " + whichFloorIsLift().getTargetedFloor();
      }

      lift.setMoving(true);

      lift.setFloor(targetedFloor);
      lift.setMoving(false);
      lift.setDirection("Not Moving");
      return "moved successfully to floor: " + targetedFloor;

    }
}


