package mskswwmz.f_i_r_e.app.mocks;

import lombok.experimental.UtilityClass;
import lombok.val;
import mskswwmz.f_i_r_e.app.persistence.entities.Firefighter;
import mskswwmz.f_i_r_e.businness.value.TrainingTypes;

import java.util.*;

@UtilityClass
public class FirefighterMock {
     public ArrayList<Firefighter> getMockedFirefighters() {
         val mockedFirefighters = new ArrayList<Firefighter>();
         val kdrs = EnumSet.of(TrainingTypes.KDR);
         val kpps = EnumSet.of(TrainingTypes.KPP);
         val none = EnumSet.noneOf(TrainingTypes.class);
         val kdrskpps = EnumSet.allOf(TrainingTypes.class);


         val trainingOrder = List.of(kdrs, kdrs, kdrskpps, kdrskpps, kpps, kpps, kpps, none, none, none);

         // Generate 20 firefighters in the same order pattern
         int totalFirefighters = 40;
         for (int i = 1; i <= totalFirefighters; i++) {
             // Pick training set based on pattern index
             val baseSet = trainingOrder.get((i - 1) % trainingOrder.size());
             // Copy the set so each firefighter has their own
             val trainingsCopy = EnumSet.copyOf(baseSet);

             mockedFirefighters.add(new Firefighter(i, null, trainingsCopy));
         }
         /*
         0 - 9 Ceradz
         10 - 19 Duszniki
         20 - 29 Bytyn
         30 - 39 Podrzewie
          */

         return mockedFirefighters;
     }
}