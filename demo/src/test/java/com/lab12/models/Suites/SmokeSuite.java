package com.lab12.models.Suites;

import org.junit.platform.suite.api.ExcludeTags;
import org.junit.platform.suite.api.IncludeTags;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectPackages("com.lab12")
@IncludeTags("smoke")
@ExcludeTags("regression")
public class SmokeSuite {
    
}
