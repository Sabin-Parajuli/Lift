package com.example.lift.controller;
import com.example.lift.model.Lift;
import com.example.lift.service.LiftService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@RequiredArgsConstructor
public class LiftController {
    private final LiftService liftService;

      @GetMapping("/krishnaValu")
       public Lift whichFloorIsLift(){
            log.info("In whichFloorIsLift");
            return liftService.whichFloorIsLift();
        }

        @PostMapping("/up")
        public String up(){
        return "Lift is coming up.\n Current floor: "+ liftService.whichFloorIsLift().getFloor() + "\n" + liftService.moveUp();
        }

        @PostMapping("/down")
        public String down(){
        return "Lift is coming down.\n Current floor:"+ liftService.whichFloorIsLift().getFloor()+ "\n" + liftService.moveDown();
        }

        @PostMapping("/call/{floor}")
        public String callLift(@PathVariable int floor){
      log.info("people are  calling at floor {}",floor);
//        return "lift is approaching to you...."+"\nYour Floor: "+ floor + "\nCurrent floor: " +liftService.getLift();
            return liftService.callLift(floor);
        }
    }

