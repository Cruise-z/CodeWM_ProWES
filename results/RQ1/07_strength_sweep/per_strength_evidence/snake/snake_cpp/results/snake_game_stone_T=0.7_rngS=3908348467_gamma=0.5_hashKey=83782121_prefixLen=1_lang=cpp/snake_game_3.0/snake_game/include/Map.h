#ifndef MAP_H
#define MAP_H

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class defines the playable area of the game and provides
 * functionality to draw the map and manage its dimensions.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance.
     * 
     * @param width The width of the game map (default: 20).
     * @param height The height of the game map (default: 20).
     */
    Map(int width = 20, int height = 20);

    /**
     * @brief Draws the game map.
     * 
     * This method outputs the current state of the map to the console.
     * In a more advanced implementation, this could render to a graphics context.
     */
    void draw() const;

    /**
     * @brief Gets the width of the game map.
     * 
     * @return The width of the map.
     */
    int getWidth() const;

    /**
     * @brief Gets the height of the game map.
     * 
     * @return The height of the map.
     */
    int getHeight() const;

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * @param x The x coordinate to check.
     * @param y The y coordinate to check.
     * @return True if the position is within the map, false otherwise.
     */
    bool isInBounds(int x, int y) const;

private:
    int width_;   ///< The width of the game map
    int height_;  ///< The height of the game map
};

#endif // MAP_H