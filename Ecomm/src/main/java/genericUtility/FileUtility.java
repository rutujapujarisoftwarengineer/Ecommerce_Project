
package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {

    public String getDataFromProperty(String key) {

        Properties pObj = new Properties();

        try (FileInputStream fis =
             new FileInputStream("./TestData/CommonData.properties")) {

            pObj.load(fis);

            String data = pObj.getProperty(key);

            if (data == null) {
                throw new RuntimeException(
                    "Property not found: " + key);
            }

            return data;

        }
        catch (IOException e) {
            throw new RuntimeException(
                "Unable to read properties file", e);
        }
    }
}
