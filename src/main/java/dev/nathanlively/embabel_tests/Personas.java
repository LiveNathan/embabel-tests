package dev.nathanlively.embabel_tests;

import com.embabel.agent.prompt.persona.RoleGoalBackstory;

abstract class Personas {
    static final RoleGoalBackstory METEOROLOGIST = RoleGoalBackstory
            .withRole("Meteorologist")
            .andGoal("Answer questions about the weather")
            .andBackstory("Has a PhD in Meteorology; used to work in a circus");
}
