package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.assertj.core.util.Arrays;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TeamTest {

    Team team;

    @BeforeEach
    public void setup() {
        team = new Team("test-team");    
    }

    @Test
    public void getName_returns_correct_name() {
       assert(team.getName().equals("test-team"));
    }

    @Test
    public void equals_same_object_returns_True() {
        assert(team.equals(team));
    }

    @Test
    public void equals_different_object_type_returns_False() {
        assertFalse(team.equals(123));
    }

    @Test
    public void equals_same_name_members() {
        Team team1 = new Team("test-team");
        team1.addMember("John D.");
        team1.addMember("Jane D.");

        Team team2 = new Team("test-team");
        team2.addMember("John D.");
        team2.addMember("Jane D.");

        assert(team1.equals(team2));
        assert(team2.equals(team1));
    }

    @Test
    public void equals_different_name() {
        Team team1 = new Team("test-team1");
        team1.addMember("John D.");
        team1.addMember("Jane D.");

        Team team2 = new Team("test-team2");
        team2.addMember("John D.");
        team2.addMember("Jane D.");
        
        assertFalse(team1.equals(team2));
        assertFalse(team2.equals(team1));
    }

    @Test
    public void equals_different_members() {
        Team team1 = new Team("test-team");
        team1.addMember("John D.");
        team1.addMember("Jane D.");

        Team team2 = new Team("test-team");
        team2.addMember("John C.");
        team2.addMember("Jane C.");
        
        assertFalse(team1.equals(team2));
        assertFalse(team2.equals(team1));
    }

    @Test
    public void toString_returns_correct_string() {
        team.addMember("John S.");
        team.addMember("Jane D.");

        assertEquals("Team(name=test-team, members=[John S., Jane D.])", team.toString());
    }

    @Test
    public void hashCode_equal_for_same() {
        Team team1 = new Team("test-team1");
        team1.addMember("John D.");
        team1.addMember("Jane D.");

        Team team2 = new Team("test-team1");
        team2.addMember("John D.");
        team2.addMember("Jane D.");

        assert(team1.hashCode() == team1.hashCode());
        assert(team1.hashCode() == team2.hashCode());
    }

    @Test
    public void hashCode_different_names() {
        Team team1 = new Team("test-team1");
        team1.addMember("John D.");
        team1.addMember("Jane D.");

        Team team2 = new Team("test-team2");
        team2.addMember("John S.");
        team2.addMember("Jane S.");

        assertFalse(team1.hashCode() == team2.hashCode());
    }

    @Test
    public void hashCode_behavior() {
        // Doesn't really make sense to test exact hashCode result, but needed for mutation test pass
        team.addMember("John S.");
        team.addMember("Jane D.");

        assertEquals(team.name.hashCode() | team.members.hashCode(), team.hashCode());
    }
}
