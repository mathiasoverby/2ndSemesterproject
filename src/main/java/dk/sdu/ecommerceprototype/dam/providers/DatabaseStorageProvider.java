package dk.sdu.ecommerceprototype.dam.providers;

import dk.sdu.ecommerceprototype.dam.Attributes;
import dk.sdu.ecommerceprototype.dam.Media;
import dk.sdu.ecommerceprototype.dam.MediaFolder;
import dk.sdu.ecommerceprototype.dam.ProductMediaAssociation;
import dk.sdu.ecommerceprototype.dam.interfaces.MediaStorageProvider;
import dk.sdu.ecommerceprototype.database.DatabaseConnection;
import org.apache.commons.io.FilenameUtils;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.*;
import java.util.*;
import java.util.Date;

public class DatabaseStorageProvider implements MediaStorageProvider {
    private static DatabaseStorageProvider instance;


    private DatabaseStorageProvider() {
    }

    public static DatabaseStorageProvider getInstance() {
        if (instance == null) {
            instance = new DatabaseStorageProvider();
        }

        return instance;
    }


    @Override
    public Collection<Media> listMedia() {
        DatabaseConnection db = DatabaseConnection.getInstance();
        try {
            PreparedStatement stmt = db.getSqlConnection().prepareStatement("SELECT * FROM media");
            ResultSet mediarows = stmt.executeQuery();
            Collection<Media> listMedia = new ArrayList<Media>();
            while (mediarows.next()) {
                UUID id = UUID.fromString(mediarows.getString(1));
                String name = mediarows.getString(2);
                String filetype = mediarows.getString(3);
                Date createdat = mediarows.getDate(4);
                URL path = new URL(mediarows.getString(5));
                Integer parent_id = mediarows.getInt(6);
                listMedia.add(new Media(id, name, filetype, createdat, path, Optional.of(parent_id)));

            }
            return listMedia;
        } catch (SQLException | MalformedURLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public Media uploadMedia(File inputFile, Optional<Integer> folder_id) throws IOException {
        UUID uuid = UUID.randomUUID();
        String fileExtension = FilenameUtils.getExtension(inputFile.getName());
        String fileName = FilenameUtils.getBaseName(inputFile.getName());

        File outputFile = null;
        try {
            outputFile = FileWriterProvider.writeFile(inputFile, uuid.toString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        DatabaseConnection db = DatabaseConnection.getInstance();

        try {
            PreparedStatement stmt = db.getSqlConnection().prepareStatement("INSERT INTO media values (?, ?, ?, ?, ?, ?)");
            stmt.setObject(1, uuid);
            stmt.setString(2, fileName);
            stmt.setString(3, fileExtension);
            stmt.setDate(4, new java.sql.Date((new Date()).getTime()));
            stmt.setString(5, outputFile.toURL().toString());

            if (folder_id.isPresent()) {
                stmt.setInt(6, folder_id.get());
            } else {
                stmt.setNull(6, Types.NULL);
            }

            stmt.executeUpdate();


            return this.getMedia(uuid);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }

    @Override
    public Media getMedia(UUID id) {
        DatabaseConnection db = DatabaseConnection.getInstance();
        try {
            PreparedStatement stmt = db.getSqlConnection().prepareStatement("SELECT * FROM media where id = ?");
            stmt.setObject(1, id);
            ResultSet mediarows = stmt.executeQuery();
            mediarows.next();

            UUID mediaid = UUID.fromString(mediarows.getString(1));
            String name = mediarows.getString(2);
            String filetype = mediarows.getString(3);
            Date createdat = mediarows.getDate(4);
            URL path = new URL(mediarows.getString(5));
            Integer parent_id = mediarows.getInt(6);

            return new Media(mediaid, name, filetype, createdat, path, Optional.of(parent_id));
        } catch (SQLException | MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Media getMedia(String attributeKey, String attributeValue) {
        return null;
    }

    @Override
    public ArrayList<Media> getMediaByProductId(int productId) {
        PreparedStatement queryStatement = null;
        try {
            ArrayList<Media> list = new ArrayList<>();
            queryStatement = DatabaseConnection.getInstance().getSqlConnection().prepareStatement("SELECT media_id FROM ProductMedia WHERE product_id = ?");
            queryStatement.setInt(1, productId);
            ResultSet queryResultSet = queryStatement.executeQuery();
            while (queryResultSet.next()) {
                UUID mediaUUID = UUID.fromString(queryResultSet.getString(1));

                Media media = this.getMedia(mediaUUID);
                list.add(media);
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ArrayList<Media> getMediaByFolderId(Optional<Integer> folderId) {
        PreparedStatement queryStatement = null;
        try {
            ArrayList<Media> list = new ArrayList<>();


            if (folderId.isPresent()) {
                queryStatement = DatabaseConnection.getInstance().getSqlConnection().prepareStatement("SELECT id FROM media WHERE folder_id = ?");
                queryStatement.setInt(1, folderId.get());
            } else {
                queryStatement = DatabaseConnection.getInstance().getSqlConnection().prepareStatement("SELECT id FROM media WHERE folder_id IS NULL");
            }

            ResultSet queryResultSet = queryStatement.executeQuery();
            while (queryResultSet.next()) {
                UUID mediaUUID = UUID.fromString(queryResultSet.getString(1));

                Media media = this.getMedia(mediaUUID);
                list.add(media);
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ArrayList<MediaFolder> getFolders(Optional<Integer> parentFolderId) {
        PreparedStatement queryStatement = null;
        try {
            ArrayList<MediaFolder> list = new ArrayList<>();


            if (parentFolderId.isPresent()) {
                queryStatement = DatabaseConnection.getInstance().getSqlConnection().prepareStatement("SELECT id, name, parent_id  FROM mediafolder WHERE parent_id = ?");
                queryStatement.setInt(1, parentFolderId.get());
            } else {
                queryStatement = DatabaseConnection.getInstance().getSqlConnection().prepareStatement("SELECT id, name, parent_id FROM mediafolder WHERE parent_id IS NULL");
            }

            ResultSet queryResultSet = queryStatement.executeQuery();
            while (queryResultSet.next()) {
                int folderId = queryResultSet.getInt(1);
                String folderName = queryResultSet.getString(2);
                // Fuck jeg hader java
                Integer parentId = queryResultSet.getObject(3) == null ? null : queryResultSet.getInt(3);

                list.add(new MediaFolder(folderId, folderName, parentId));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public MediaFolder getFolderById(int id) {
        try {
            PreparedStatement queryStatement = DatabaseConnection.getInstance().getSqlConnection().prepareStatement("SELECT id, name, parent_id  FROM mediafolder WHERE id = ?");
            queryStatement.setInt(1, id);

            ResultSet queryResultSet = queryStatement.executeQuery();
            if (queryResultSet.next()) {
                int folderId = queryResultSet.getInt(1);
                String folderName = queryResultSet.getString(2);
                Integer parentId = queryResultSet.getObject(3) == null ? null : queryResultSet.getInt(3);

                return new MediaFolder(folderId, folderName, parentId);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public ArrayList<MediaFolder> getFolderPath(MediaFolder folder) {
        ArrayList<MediaFolder> folderStructure = new ArrayList<>();

        MediaFolder currentFolder = folder;
        folderStructure.add(currentFolder);
        while (currentFolder.getParentId() != null) {
            MediaFolder parent = this.getFolderById(currentFolder.getParentId());
            folderStructure.addFirst(parent);
            currentFolder = parent;
        }


        return folderStructure;
    }

    @Override
    public ArrayList<Media> searchMedia(String query) {
        DatabaseConnection db = DatabaseConnection.getInstance();
        ArrayList<Media> results = new ArrayList<>();

        List<String> keywords = Arrays.stream(query.split(" ")).toList();
        try {
            StringBuilder sql = new StringBuilder("SELECT id FROM media where ");

            ArrayList<String> parameters = new ArrayList<>();

            for (String keyword: keywords) {
                sql.append("(name LIKE ?)");
                parameters.add(keyword);
                if (!Objects.equals(keywords.getLast(), keyword)) {
                    sql.append(" OR ");
                }
            }

            // Attributes
            sql.append(" OR id IN (SELECT media_id from attributes where ");

            for (String keyword: keywords) {
                sql.append("(attribute_value LIKE ?)");
                parameters.add(keyword);
                if (!Objects.equals(keywords.getLast(), keyword)) {
                    sql.append(" OR ");
                }
            }

            sql.append(')');

            PreparedStatement ps = db.getSqlConnection().prepareStatement(sql.toString());



            for (int i = 0; i < parameters.size(); i++) {
                ps.setString(i + 1, "%" + parameters.get(i) + "%");
            }

            ResultSet queryResultSet = ps.executeQuery();

            while (queryResultSet.next()) {
                Media media = this.getMedia(UUID.fromString(queryResultSet.getString(1)));
                results.add(media);
            }


            return results;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public MediaFolder createFolder(String name, Optional<Integer> parentId) {
        DatabaseConnection db = DatabaseConnection.getInstance();

        try {
            PreparedStatement stmt = db.getSqlConnection().prepareStatement("INSERT INTO mediafolder values (DEFAULT, ?, ?)", Statement.RETURN_GENERATED_KEYS);

            if (parentId.isPresent()) {
                stmt.setInt(1, parentId.get());
            } else {
                stmt.setNull(1, Types.NULL);
            }

            stmt.setString(2, name);

            stmt.executeUpdate();

            ResultSet generatedKeys = stmt.getGeneratedKeys();
            generatedKeys.next();
            return this.getFolderById(generatedKeys.getInt(1));

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean deleteFolder(MediaFolder folder) {
        DatabaseConnection db = DatabaseConnection.getInstance();
        try {
            PreparedStatement stmt = db.getSqlConnection().prepareStatement("DELETE FROM mediafolder where id = ?");
            stmt.setInt(1, folder.getId());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    @Override
    public boolean deleteMedia(UUID id) {
        Media deletefile = this.getMedia(id);
        ArrayList<Attributes> list = this.getAttribute(deletefile.getUuid());
        list.forEach(attributes -> this.deleteAttribute(attributes.getId()));

        DatabaseConnection db = DatabaseConnection.getInstance();
        try {
            PreparedStatement stmt = db.getSqlConnection().prepareStatement("DELETE FROM media where id = ?");
            stmt.setObject(1, id);
            stmt.executeUpdate();
            Files.deleteIfExists(Path.of(deletefile.getPath().toURI()));
            return true;
        } catch (SQLException | IOException | URISyntaxException e) {
            throw new RuntimeException(e);
        }

    }

    public boolean deleteAttribute (int id) {
        DatabaseConnection db = DatabaseConnection.getInstance();
        try {
            PreparedStatement statement = db.getSqlConnection().prepareStatement("DELETE FROM Attributes where id = ?");
            statement.setInt(1,id);
            statement.executeUpdate();
            return true;


        } catch (SQLException e) {
            return false;
        }
    }


    public void associateMediaWithProduct(UUID mediaID, int productID) {
        // Will throw if media does not exist
        Media media = this.getMedia(mediaID);
        DatabaseConnection db = DatabaseConnection.getInstance();
        try {
            PreparedStatement stmt = db.getSqlConnection().prepareStatement("INSERT INTO productmedia values (DEFAULT, ?, ?)");
            stmt.setInt(1, productID);
            stmt.setObject(2, media.getUuid());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void removeMediaProductAssociation(int associationId) {
        // Will throw if media does not exist
        DatabaseConnection db = DatabaseConnection.getInstance();
        try {
            PreparedStatement stmt = db.getSqlConnection().prepareStatement("DELETE from productmedia where id = ?");
            stmt.setInt(1, associationId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public ArrayList<ProductMediaAssociation> getAssociatedProducts(UUID mediaId) {
        DatabaseConnection db = DatabaseConnection.getInstance();

        ArrayList<ProductMediaAssociation> associations = new ArrayList<>();
        try {
            PreparedStatement stmt = db.getSqlConnection().prepareStatement("select * from productmedia where media_id = ?");
            stmt.setObject(1, mediaId);
            ResultSet rows = stmt.executeQuery();

            while (rows.next()) {
                int id = rows.getInt(1);
                int productId = rows.getInt(2);
                ProductMediaAssociation association = new ProductMediaAssociation(id, productId, mediaId);
                associations.add(association);
            }

            return associations;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public void setAttribute(UUID mediaID, String value) {

        DatabaseConnection db = DatabaseConnection.getInstance();
        try {
            PreparedStatement statement = db.getSqlConnection().prepareStatement("INSERT INTO Attributes values (DEFAULT,?,?)");
            statement.setObject(1, mediaID);
            statement.setString(2, value);


            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public ArrayList<Attributes> getAttribute(UUID mediaID) {
        DatabaseConnection db = DatabaseConnection.getInstance();
        ArrayList<Attributes> listAttribute = new ArrayList<Attributes>();
        try {
            PreparedStatement statement = db.getSqlConnection().prepareStatement("SELECT * FROM Attributes where media_id = ?");
            statement.setObject(1, mediaID);
            ResultSet rows = statement.executeQuery();
            while (rows.next()) {
                int AttributeID = rows.getInt(1);
                UUID mediaid = UUID.fromString(rows.getString(2));
                String attributevalue = rows.getString(3);

                Attributes attribute = new Attributes(attributevalue, mediaid, AttributeID);
                listAttribute.add(attribute);

            }
            return listAttribute;


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
