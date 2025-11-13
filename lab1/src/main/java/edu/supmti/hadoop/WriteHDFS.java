package edu.supmti.hadoop;

import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class WriteHDFS {
    public static void main(String[] args) throws IOException {
        // Vérifier les arguments
        if (args.length < 1) {
            System.err.println("Usage: WriteHDFS <chemin_fichier_hdfs> [contenu]");
            System.exit(1);
        }

        String filePath = args[0];
        String content = (args.length > 1) ? args[1] : "Bonjour tout le monde !";

        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);
        FSDataOutputStream outStream = null;

        try {
            Path path = new Path(filePath);

            // Vérifier si le fichier existe déjà
            if (fs.exists(path)) {
                System.out.println("Le fichier existe déjà. Écrasement...");
                fs.delete(path, false); // Supprimer le fichier existant
            }

            // Créer un nouveau fichier
            outStream = fs.create(path);

            // Écrire dans le fichier
            outStream.writeUTF(content);
            outStream.writeUTF("\nFichier créé avec WriteHDFS");
            outStream.writeUTF("\nTimestamp: " + System.currentTimeMillis());

            System.out.println("Fichier créé avec succès: " + filePath);
            System.out.println("Contenu écrit: " + content);

        } catch (IOException e) {
            System.err.println("Erreur lors de l'écriture du fichier:");
            e.printStackTrace();
        } finally {
            // Fermer les ressources
            if (outStream != null) {
                outStream.close();
            }
            if (fs != null) {
                fs.close();
            }
        }
    }
}