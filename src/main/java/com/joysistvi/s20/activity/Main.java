package com.joysistvi.s20.activity;

import java.sql.*;

public class Main {
    static String url = "jdbc:mysql://localhost:3306/studio_db";
    static String username = "root";
    static String password = "";

    public static void main(String[] args) {

        // ARTISTS

        viewAllArtists();
//        createArtist();
//        updateArtist();
//        searchArtist();
//        archiveArtist();
//        archiveArtist();
//        viewAllArchivedArtists();
//        restoreArtist();
//        deleteArtist();


        // ALBUMS

        viewAllAlbums();
//        createAlbum("Midnights", 2022, 1);
//        updateAlbum(1, "Updated Album", 2024, 1);
//        searchAlbums("Mid");
//        archiveAlbum(1);
//        viewAllArchivedAlbums();
//        restoreAlbum(1);
//        deleteAlbum(1);


        // SONGS

        viewAllSongs();
//        createSong("Anti-Hero", "Pop", "3:20", 1);
//        updateSong(1, "Updated Song", "Pop", "3:30", 1);
//        searchSongs("Anti");
//        archiveSong(1);
//        viewAllArchivedSongs();
//        restoreSong(1);
//        deleteSong(1);

    }

    static Connection connect() throws SQLException {
        return DriverManager.getConnection(url, username, password);

    }

    static void viewAllArtists() {
        String query = "SELECT * FROM artists WHERE is_archived = 0";

        // Try-with resources automatically closes Connection, Statement and ResultSet
        try (Connection conn = connect();
             Statement stmnt = conn.createStatement(); // Create Statement object to send SQL statement
             ResultSet res = stmnt.executeQuery(query); // Execute query and store the returned rows to resultset
        ) {
            System.out.println("\n----- Artists -----"); // Table Header
            System.out.printf("%-4s %-20s%n", "ID", "Name");

            //  res.next() moves the cursor row-by-row; return false when no more rows remain
            while (res.next()) {
                int id = res.getInt("id");
                String name = res.getString("name");

                // Print each row aligned with the header widths above.
                System.out.printf("%-4d %-20s%n", id, name);
            }
        } catch (SQLException e) {
            System.out.println("Read Artists: " + e.getMessage());
        }
    }

    static void viewAllArchivedArtists() {
        String query = "SELECT * FROM artists WHERE is_archived = 1";

        // Try-with resources automatically closes Connection, Statement and ResultSet
        try (Connection conn = connect();
             Statement stmnt = conn.createStatement(); // Create Statement object to send SQL statement
             ResultSet res = stmnt.executeQuery(query); // Execute query and store the returned rows to resultset
        ) {
            System.out.println("\n----- Artists -----"); // Table Header
            System.out.printf("%-4s %-20s%n", "ID", "Name");

            //  res.next() moves the cursor row-by-row; return false when no more rows remain
            while (res.next()) {
                int id = res.getInt("id");
                String name = res.getString("name");

                // Print each row aligned with the header widths above.
                System.out.printf("%-4d %-20s%n", id, name);
            }
        } catch (SQLException e) {
            System.out.println("Read Artists: " + e.getMessage());
        }
    }

    static void createArtist(String name) {
        String query = "INSERT INTO artists (name) VALUES (?)";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query);
        ) {
            prep.setString(1, name);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist " + name + " added successfully!\n");
                // RAW (Read After Write)
                viewAllArtists();
            } else {
                System.out.println("\nNo artists was inserted.");
            }
        } catch (Exception e) {
            System.out.println("Create Artist Error: " + e.getMessage());
        }
    }

    // Updates the name of an artist based on the supplied ID.
    static void updateArtist(int artistId, String newArtistName) {

        String query = "UPDATE artists SET name = ? WHERE id = ?";

        try (Connection connection = connect();
             PreparedStatement prep = connection.prepareStatement(query)) {

            prep.setString(1, newArtistName);
            prep.setInt(2, artistId);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist updated successfully!");
                viewAllArtists();
            } else {
                System.out.println("\nNo artist was updated. Check the artist ID.");
            }

        } catch (SQLException e) {
            System.out.println("Update Artist Error: " + e.getMessage());
        }
    }

    // Hard Delete / Permanent Delete
    static void deleteArtist(int artistId) {

        String query = "DELETE FROM artists WHERE id = ?";

        try (Connection connection = connect();
             PreparedStatement prep = connection.prepareStatement(query)) {

            prep.setInt(1, artistId);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist deleted permanently.");
                viewAllArtists();
            } else {
                System.out.println("\nNo artist was deleted. Check the artist ID.");
            }

        } catch (SQLException e) {
            System.out.println("Delete Artist Error: " + e.getMessage());
        }
    }

    // Soft Delete / Archive
    static void archiveArtist(int artistId) {
        String query = "UPDATE artists SET is_archived = 1 WHERE id = ?";

        try (Connection connection = connect();
             PreparedStatement prep = connection.prepareStatement(query)) {

            prep.setInt(1, artistId);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist archived successfully.");
                viewAllArtists();
            } else {
                System.out.println("\nNo artist was archived. Check the artist ID.");
            }

        } catch (SQLException e) {
            System.out.println("Archive Artist Error: " + e.getMessage());
        }
    }

    static void restoreArtist(int artistId) {
        String query = "UPDATE artists SET is_archived = 0 WHERE id = ?";

        try (Connection connection = connect();
             PreparedStatement prep = connection.prepareStatement(query)) {

            prep.setInt(1, artistId);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist restored successfully.");
                viewAllArtists();
            } else {
                System.out.println("\nNo artist was restored. Check the artist ID.");
            }

        } catch (SQLException e) {
            System.out.println("Restore Artist Error: " + e.getMessage());
        }
    }

    static void searchArtist(String artistNameKeyword) {

        String query = "SELECT * FROM artists WHERE name LIKE ? AND is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query);
        ) {
            prep.setString(1, "%" + artistNameKeyword + "%");

            try (ResultSet res = prep.executeQuery();) {
                System.out.println("\n----- Artist Search Result -----"); // Table Header
                System.out.printf("%-4s %-20s%n", "ID", "Name");

                boolean hasRows = false;
                while (res.next()) {
                    hasRows = true;
                    int id = res.getInt("id");
                    String name = res.getString("name");

                    System.out.printf("%-4d %-20s%n", id, name);
                }

                if (!hasRows) {
                    System.out.println("No matching active artists found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Search Artist Error: " + e.getMessage());
        }
    }

    // [SECTION] ALBUMS CRUD

    //  Read all active albums
    static void viewAllAlbums() {

        String query = "SELECT albums.id, albums.name, albums.year, " +
                "artists.name AS artist_name " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.is_archived = 0";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)) {

            System.out.println("\n----- Albums -----");
            System.out.printf("%-5s %-25s %-10s %-25s%n",
                    "ID", "Album Name", "Year", "Artist Name");

            boolean hasRows = false;

            while (res.next()) {
                hasRows = true;

                int id = res.getInt("id");
                String name = res.getString("name");
                int year = res.getInt("year");
                String artistName = res.getString("artist_name");

                System.out.printf("%-5d %-25s %-10d %-25s%n",
                        id, name, year, artistName);
            }

            if (!hasRows) {
                System.out.println("No active albums found.");
            }

        } catch (SQLException e) {
            System.out.println("Read Albums Error: " + e.getMessage());
        }
    }


    //  Create an album
    static void createAlbum(String name, int year, int artistId) {

        String query = "INSERT INTO albums (name, year, artist_id) VALUES (?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, name);
            prep.setInt(2, year);
            prep.setInt(3, artistId);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nAlbum added successfully!");
                viewAllAlbums();
            } else {
                System.out.println("\nNo album was inserted.");
            }

        } catch (SQLException e) {
            System.out.println("Create Album Error: " + e.getMessage());
        }
    }


    //  Update an album
    static void updateAlbum(int id, String name, int year, int artistId) {

        String query = "UPDATE albums SET name = ?, year = ?, artist_id = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, name);
            prep.setInt(2, year);
            prep.setInt(3, artistId);
            prep.setInt(4, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nAlbum updated successfully!");
                viewAllAlbums();
            } else {
                System.out.println("\nNo album was updated. Check the album ID.");
            }

        } catch (SQLException e) {
            System.out.println("Update Album Error: " + e.getMessage());
        }
    }


    //  Delete an album (Permanent Delete)
    static void deleteAlbum(int id) {

        String query = "DELETE FROM albums WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nAlbum deleted permanently.");
                viewAllAlbums();
            } else {
                System.out.println("\nNo album was deleted. Check the album ID.");
            }

        } catch (SQLException e) {
            System.out.println("Delete Album Error: " + e.getMessage());
            System.out.println("Note: An album cannot be deleted if songs still reference it.");
        }
    }


    //  Search albums
    static void searchAlbums(String keyword) {

        String query = "SELECT albums.id, albums.name, albums.year, " +
                "artists.name AS artist_name " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.name LIKE ? AND albums.is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, "%" + keyword + "%");

            try (ResultSet res = prep.executeQuery()) {

                System.out.println("\n----- Album Search Results -----");
                System.out.printf("%-5s %-25s %-10s %-25s%n",
                        "ID", "Album Name", "Year", "Artist Name");

                boolean hasRows = false;

                while (res.next()) {
                    hasRows = true;

                    int id = res.getInt("id");
                    String name = res.getString("name");
                    int year = res.getInt("year");
                    String artistName = res.getString("artist_name");

                    System.out.printf("%-5d %-25s %-10d %-25s%n",
                            id, name, year, artistName);
                }

                if (!hasRows) {
                    System.out.println("No matching active albums found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Search Albums Error: " + e.getMessage());
        }
    }


    //  View archived albums
    static void viewAllArchivedAlbums() {

        String query = "SELECT albums.id, albums.name, albums.year, " +
                "artists.name AS artist_name " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.is_archived = 1";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)) {

            System.out.println("\n----- Archived Albums -----");
            System.out.printf("%-5s %-25s %-10s %-25s%n",
                    "ID", "Album Name", "Year", "Artist Name");

            boolean hasRows = false;

            while (res.next()) {
                hasRows = true;

                int id = res.getInt("id");
                String name = res.getString("name");
                int year = res.getInt("year");
                String artistName = res.getString("artist_name");

                System.out.printf("%-5d %-25s %-10d %-25s%n",
                        id, name, year, artistName);
            }

            if (!hasRows) {
                System.out.println("No archived albums found.");
            }

        } catch (SQLException e) {
            System.out.println("Read Archived Albums Error: " + e.getMessage());
        }
    }


    //  Archive an album (Soft Delete)
    static void archiveAlbum(int id) {

        String query = "UPDATE albums SET is_archived = 1 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nAlbum archived successfully!");
                viewAllAlbums();
            } else {
                System.out.println("\nNo album was archived. Check the album ID.");
            }

        } catch (SQLException e) {
            System.out.println("Archive Album Error: " + e.getMessage());
        }
    }


    //  Restore an album
    static void restoreAlbum(int id) {

        String query = "UPDATE albums SET is_archived = 0 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nAlbum restored successfully!");
                viewAllAlbums();
            } else {
                System.out.println("\nNo album was restored. Check the album ID.");
            }

        } catch (SQLException e) {
            System.out.println("Restore Album Error: " + e.getMessage());
        }
    }


// [SECTION] SONGS CRUD

    //  Read all active songs
    static void viewAllSongs() {

        String query = "SELECT songs.id, songs.title, songs.genre, " +
                "songs.length, songs.is_archived, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.is_archived = 0";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)) {

            System.out.println("\n----- Songs -----");
            System.out.printf("%-5s %-25s %-15s %-12s %-12s %-25s%n",
                    "ID", "Title", "Genre", "Length", "Archived", "Album Name");

            boolean hasRows = false;

            while (res.next()) {
                hasRows = true;

                int id = res.getInt("id");
                String title = res.getString("title");
                String genre = res.getString("genre");
                String length = res.getString("length");
                boolean isArchived = res.getBoolean("is_archived");
                String albumName = res.getString("album_name");

                System.out.printf("%-5d %-25s %-15s %-12s %-12s %-25s%n",
                        id, title, genre, length, isArchived, albumName);
            }

            if (!hasRows) {
                System.out.println("No active songs found.");
            }

        } catch (SQLException e) {
            System.out.println("Read Songs Error: " + e.getMessage());
        }
    }


    //  Create a song
    static void createSong(String title, String genre, String length, int albumId) {

        String query = "INSERT INTO songs (title, genre, length, album_id) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, title);
            prep.setString(2, genre);
            prep.setString(3, length);
            prep.setInt(4, albumId);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nSong added successfully!");
                viewAllSongs();
            } else {
                System.out.println("\nNo song was inserted.");
            }

        } catch (SQLException e) {
            System.out.println("Create Song Error: " + e.getMessage());
            System.out.println("Check if the selected album ID exists.");
        }
    }


    //  Update a song
    static void updateSong(int id, String title, String genre,
                           String length, int albumId) {

        String query = "UPDATE songs SET title = ?, genre = ?, " +
                "length = ?, album_id = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, title);
            prep.setString(2, genre);
            prep.setString(3, length);
            prep.setInt(4, albumId);
            prep.setInt(5, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nSong updated successfully!");
                viewAllSongs();
            } else {
                System.out.println("\nNo song was updated. Check the song ID.");
            }

        } catch (SQLException e) {
            System.out.println("Update Song Error: " + e.getMessage());
        }
    }


    //  Delete a song (Permanent Delete)
    static void deleteSong(int id) {

        String query = "DELETE FROM songs WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nSong deleted permanently.");
                viewAllSongs();
            } else {
                System.out.println("\nNo song was deleted. Check the song ID.");
            }

        } catch (SQLException e) {
            System.out.println("Delete Song Error: " + e.getMessage());
        }
    }


    //  Search songs
    static void searchSongs(String keyword) {

        String query = "SELECT songs.id, songs.title, songs.genre, " +
                "songs.length, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.title LIKE ? AND songs.is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, "%" + keyword + "%");

            try (ResultSet res = prep.executeQuery()) {

                System.out.println("\n----- Song Search Results -----");
                System.out.printf("%-5s %-25s %-15s %-12s %-25s%n",
                        "ID", "Title", "Genre", "Length", "Album Name");

                boolean hasRows = false;

                while (res.next()) {
                    hasRows = true;

                    int id = res.getInt("id");
                    String title = res.getString("title");
                    String genre = res.getString("genre");
                    String length = res.getString("length");
                    String albumName = res.getString("album_name");

                    System.out.printf("%-5d %-25s %-15s %-12s %-25s%n",
                            id, title, genre, length, albumName);
                }

                if (!hasRows) {
                    System.out.println("No matching active songs found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Search Songs Error: " + e.getMessage());
        }
    }


    //  View archived songs
    static void viewAllArchivedSongs() {

        String query = "SELECT songs.id, songs.title, songs.genre, " +
                "songs.length, songs.is_archived, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.is_archived = 1";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)) {

            System.out.println("\n----- Archived Songs -----");
            System.out.printf("%-5s %-25s %-15s %-12s %-12s %-25s%n",
                    "ID", "Title", "Genre", "Length", "Archived", "Album Name");

            boolean hasRows = false;

            while (res.next()) {
                hasRows = true;

                int id = res.getInt("id");
                String title = res.getString("title");
                String genre = res.getString("genre");
                String length = res.getString("length");
                boolean isArchived = res.getBoolean("is_archived");
                String albumName = res.getString("album_name");

                System.out.printf("%-5d %-25s %-15s %-12s %-12s %-25s%n",
                        id, title, genre, length, isArchived, albumName);
            }

            if (!hasRows) {
                System.out.println("No archived songs found.");
            }

        } catch (SQLException e) {
            System.out.println("Read Archived Songs Error: " + e.getMessage());
        }
    }


    //  Archive a song (Soft Delete)
    static void archiveSong(int id) {

        String query = "UPDATE songs SET is_archived = 1 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nSong archived successfully!");
                viewAllSongs();
            } else {
                System.out.println("\nNo song was archived. Check the song ID.");
            }

        } catch (SQLException e) {
            System.out.println("Archive Song Error: " + e.getMessage());
        }
    }


    //  Restore a song
    static void restoreSong(int id) {

        String query = "UPDATE songs SET is_archived = 0 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nSong restored successfully!");
                viewAllSongs();
            } else {
                System.out.println("\nNo song was restored. Check the song ID.");
            }

        } catch (SQLException e) {
            System.out.println("Restore Song Error: " + e.getMessage());
        }
    }




}

/*
        - DML (Data Manipulation Language): INSERT, UPDATE, DELETE (adds, modifies, or removes data).
            Typically uses PreparedStatement (specially with '?' parameters to presvent SQL injection)
            and executeUpdate(). which returns the nubmer of affected rows (int)
        - DQL (Data Query Language): SELECT (reads/fetches data from the database).
            Uses executeQuery, which returns a ResultSet.
            Typically uses Statement when there are no parameters.
            NOte: Even for SELECT queries, we still use PreparedStatement whenever there are '?' filters (e.g., WHERE name LIKE ? or WHERE id = ?).
     */