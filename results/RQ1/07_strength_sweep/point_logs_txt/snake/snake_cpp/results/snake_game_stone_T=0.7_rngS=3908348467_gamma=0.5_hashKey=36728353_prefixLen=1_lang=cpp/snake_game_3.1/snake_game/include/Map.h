#ifndef MAP_H
#define MAP_H

/**
 * @brief Represents the game map boundaries.
 * 
 * The Map class defines the dimensions of the game area and provides
 * methods to access map properties such as width and height.
 */
class Map {
public:
    /**
     * @brief Construct a new Map object.
     * 
     * Initializes the map with specified width and height.
     * 
     * @param width The width of the map in grid units.
     * @param height The height of the map in grid units.
     */
    Map(int width, int height);

    /**
     * @brief Get the width of the map.
     * 
     * @return The width of the map.
     */
    int getWidth() const;

    /**
     * @brief Get the height of the map.
     * 
     * @return The height of the map.
     */
    int getHeight() const;

private:
    int width_;   ///< The width of the game map
    int height_;  ///< The height of the game map
};

#endif // MAP_H