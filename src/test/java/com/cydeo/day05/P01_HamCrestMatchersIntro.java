package com.cydeo.day05;

import static org.hamcrest.Matchers.*;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.hamcrest.MatcherAssert.*;
import static org.junit.jupiter.api.Assertions.*;

public class P01_HamCrestMatchersIntro {
    @Test
    public void test1() {

        assertEquals(5+3,8);

        assertThat(3 + 5, is(8));
        assertThat(3 + 5, is(equalTo(8)));
        assertThat(3 + 5, is(equalTo(8)));

        assertThat(5-3,is(greaterThanOrEqualTo(2)));
        assertThat(5-3,is(greaterThan(1)));
        assertThat(5-3,is(lessThanOrEqualTo(3)));
    }

    @Test
    public void test2() {
        String str ="API is fun!";
        assertThat(str, is(equalTo("API is fun!")));
        assertThat(str, not(equalTo("API is funn!")));
        assertThat(str,equalToIgnoringCase("api is fun!"));

        assertThat(str, startsWith("API"));
        assertThat(str,startsWithIgnoringCase("api"));

        assertThat(str,endsWith("fun!"));
        assertThat(str,endsWithIgnoringCase("FUN!"));

        assertThat(str,containsString("fun!"));
    }

    @Test
    public void testCollections() {
        List<Integer> number = Arrays.asList(3,7,5,55,33,76);

        assertThat(number, hasSize(6));
        assertThat(number,hasItem(33));
        assertThat(number,hasItems(5,3,55));

        assertThat(number,everyItem(greaterThanOrEqualTo(2)));

        assertThat(number, containsInRelativeOrder(3,7,5));
        assertThat(number, containsInRelativeOrder(5,55,33));
        assertThat(number, containsInRelativeOrder(5,76));
        //assertThat(number, containsInRelativeOrder(5,3,76));
        assertThat(number,containsInAnyOrder(76,3,7,5,55,33));

    }
}
