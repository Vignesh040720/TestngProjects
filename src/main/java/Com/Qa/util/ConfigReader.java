package Com.Qa.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

	private Properties prop;

	public Properties init_prop() throws IOException {

		prop = new Properties();

		FileInputStream f = new FileInputStream(".src/test/resources/config/config.properties ");
		prop.load(f);

		return prop;

	}
}
