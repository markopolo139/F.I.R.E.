package mskswwmz.f_i_r_e.app.mocks;

import mskswwmz.f_i_r_e.app.persistence.entities.Firefighter;
import mskswwmz.f_i_r_e.businness.value.TrainingTypes;

import java.util.*;

public class FirefighterMock {
     public static ArrayList<Firefighter> getMockedFirefighters() {
         ArrayList<Firefighter> mockedFirefighters = new ArrayList<>();
         EnumSet<TrainingTypes> kdrs = EnumSet.of(TrainingTypes.KDR);
         EnumSet<TrainingTypes> kpps = EnumSet.of(TrainingTypes.KPP);
         EnumSet<TrainingTypes> none = EnumSet.noneOf(TrainingTypes.class);
         EnumSet<TrainingTypes> kdrskpps = EnumSet.allOf(TrainingTypes.class);


         List<EnumSet<TrainingTypes>> trainingOrder = List.of(kdrs, kdrs, kdrskpps, kdrskpps, kpps, kpps, kpps, none, none, none);

         // Generate 20 firefighters in the same order pattern
         int totalFirefighters = 40;
         for (int i = 1; i <= totalFirefighters; i++) {
             // Pick training set based on pattern index
             EnumSet<TrainingTypes> baseSet = trainingOrder.get((i - 1) % trainingOrder.size());
             // Copy the set so each firefighter has their own
             EnumSet<TrainingTypes> trainingsCopy = EnumSet.copyOf(baseSet);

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