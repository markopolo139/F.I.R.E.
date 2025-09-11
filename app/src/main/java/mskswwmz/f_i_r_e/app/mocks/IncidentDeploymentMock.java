package mskswwmz.f_i_r_e.app.mocks;

import mskswwmz.f_i_r_e.app.persistence.entities.IncidentDeployment;

import java.util.ArrayList;

public class IncidentDeploymentMock {
    public static ArrayList<IncidentDeployment> getMockedIncidentDeployments() {
        ArrayList<IncidentDeployment> incidentDeployments = new ArrayList<>();

        IncidentDeployment incident = new IncidentDeployment(1);


        return incidentDeployments;
    }
}