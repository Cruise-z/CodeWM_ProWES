#ifndef MAP_H
#define MAP_H

/**
 * @brief Represents the game map and its boundaries
 * 
 * This class manages the game map dimensions and provides
 * functionality for drawing the map.
 */
class Map {
public:
    /**
     * @brief Construct a new Map object
     * 
     * @param width the width of the map
     * @param height the height of the map
     */
    Map(int width = 20, int height = 20);

    /**
     * @brief Destroy the Map object
     */
    ~Map();

    /**
     * @brief Draw the game map
     * 
     * This method handles the rendering of the game map.
     * Implementation may vary depending on the display system.
     */
    void draw() const;

    /**
     * @brief Get the width of the map
     * 
     * @return int the width of the map
     */
    int getWidth() const;

    /**
     * @brief Get the height of the map
     * 
     * @return int the height of the map
     */
    int getHeight() const;

    /**
     * @brief Check if a position is within map boundaries
     * 
     * @param x the x coordinate to check
     * @param y the y coordinate to check
     * @return true if position is within bounds
     * @return false if position is outside bounds
     */
    bool isInBounds(int x, int y) const;

private:
    // Map dimensions
    int width_;
    int height_;
};

#endif // MAP_H