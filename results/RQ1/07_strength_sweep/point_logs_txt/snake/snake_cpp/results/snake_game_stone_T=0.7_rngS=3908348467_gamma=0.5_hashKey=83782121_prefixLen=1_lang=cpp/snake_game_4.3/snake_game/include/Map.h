#ifndef MAP_H
#define MAP_H

/**
 * @brief Represents the game map and its boundaries
 * 
 * This class manages the game map dimensions and provides functionality
 * for drawing the map. It defines the playable area of the game.
 */
class Map {
public:
    /**
     * @brief Construct a new Map object
     * 
     * @param width Width of the map in cells
     * @param height Height of the map in cells
     */
    Map(int width = 20, int height = 20);

    /**
     * @brief Get the width of the map
     * 
     * @return int The width in cells
     */
    int getWidth() const;

    /**
     * @brief Get the height of the map
     * 
     * @return int The height in cells
     */
    int getHeight() const;

    /**
     * @brief Draw the game map
     * 
     * This method would typically output the map to console or render it
     * using a graphics system. For this implementation, it's a placeholder.
     */
    void draw() const;

private:
    int width_;     ///< Width of the map in cells
    int height_;    ///< Height of the map in cells
};

#endif // MAP_H