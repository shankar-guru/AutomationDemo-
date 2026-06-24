package com.Test_Runner;

import org.junit.BeforeClass;
import org.junit.runner.RunWith;

import com.Base_Class.BaseClass;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/java/com.Feature_File",
glue = {"com.Step_Definition"},	
dryRun = !true,
plugin= {"pretty","html:reports/Webreport.html","json:reports/WebReportjson.json"},
tags="")
public class TestRunner {

	@BeforeClass
	public static void setup() {
		BaseClass.LaunchBrowser();
		
	}
}
