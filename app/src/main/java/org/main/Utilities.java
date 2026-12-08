package org.main;

import java.nio.file.Path;
import java.nio.file.Paths;

public class Utilities {
	public static Path getconfigDir () {
		String userHome = System.getProperty("user.home");
		Path configDir = Paths.get(userHome, ".config", Config.AppName);
		return configDir;
	}
}
