## Purpose

Refresher course on Selenium with Java. 

## Known Issues

``*`` Aug 08, 2025 8:15:51 PM org.openqa.selenium.devtools.CdpVersionFinder findNearestMatch
WARNING: Unable to find CDP implementation matching 139
Aug 08, 2025 8:15:51 PM org.openqa.selenium.chromium.ChromiumDriver lambda$new$5
WARNING: Unable to find version of CDP to use for 139.0.3405.86. You may need to include a dependency on a specific version of the CDP using something similar to `org.seleniumhq.selenium:selenium-devtools-v86:4.21.0` where the version ("v86") matches the version of the chromium-based browser you're using and the version number of the artifact is the same as Selenium's.```

* This warning is due to EdgeDriver's latest version (139) not having a matching CDP. The same warning is thrown for ChromeDriver. 
* This does not affect basic Selenium functionality but may impact advanced DevTools features. A future update to Selenium or inclusion of a matching CDP module (e.g., `selenium-devtools-v139`) should resolve this.

**Temporary Workaround**: Use a browser version with known CDP support (e.g., Chrome v117 with `selenium-devtools-v117`) or avoid CDP-dependent features until support is added.