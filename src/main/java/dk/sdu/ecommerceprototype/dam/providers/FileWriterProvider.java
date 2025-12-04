package dk.sdu.ecommerceprototype.dam.providers;

import dk.sdu.ecommerceprototype.Root;
import org.apache.commons.io.FilenameUtils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileWriterProvider {


    public static File writeFile(File inputFile, String name) throws IOException {
        String fileExtension = FilenameUtils.getExtension(inputFile.getName());
        String destFolder = System.getProperty("user.home") + "/ecommerce-dam/";

        Path destFolderPath = Path.of(destFolder);
        if (!Files.exists(destFolderPath)) {
            Files.createDirectory(destFolderPath);
        }

        String outputPath = destFolder + name + "." + fileExtension;
        File outputFile = new File(outputPath);
        Files.copy(inputFile.toPath(), outputFile.toPath());
        return outputFile;
    }
}
