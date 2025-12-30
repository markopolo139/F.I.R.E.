package mskswwmz.f_i_r_e.infrastructure.config.db;

import lombok.experimental.UtilityClass;
import lombok.val;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

import mskswwmz.f_i_r_e.app.entities.AppFirefighter;
import mskswwmz.f_i_r_e.businness.value.TrainingTypes;

@UtilityClass
public class FirefighterMock {
     public ArrayList<AppFirefighter> getMockedFirefighters() {
         val mockedFirefighters = new ArrayList<AppFirefighter>();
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

             mockedFirefighters.add(new AppFirefighter(i, trainingsCopy));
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