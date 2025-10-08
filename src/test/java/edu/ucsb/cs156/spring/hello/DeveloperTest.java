package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashSet;

public class DeveloperTest {

    @Test
    public void testPrivateConstructor() throws Exception {
        // this hack is from https://www.timomeinen.de/2013/10/test-for-private-constructor-to-get-full-code-coverage/
        Constructor<Developer> constructor = Developer.class.getDeclaredConstructor();
        assertTrue(Modifier.isPrivate(constructor.getModifiers()),"Constructor is not private");

        constructor.setAccessible(true);
        constructor.newInstance();
    }

    @Test
    public void getName_returns_correct_name() {
        assertEquals("Adam W.", Developer.getName());
    }

    @Test
    public void getGithubId_returns_correct_id() {
        assertEquals("adamw3455", Developer.getGithubId());
    }

    @Test
    public void getTeam_returns_correct_team() {
        Team team = new Team("f25-03");
        team.addMember("Dylan C.");
        team.addMember("Joshua C.");
        team.addMember("Tarang S.");
        team.addMember("Adam Yitao W.");
        team.addMember("Terry Z.");
        team.addMember("Chenchang W.");
        assertEquals(team, Developer.getTeam());
    }
}
