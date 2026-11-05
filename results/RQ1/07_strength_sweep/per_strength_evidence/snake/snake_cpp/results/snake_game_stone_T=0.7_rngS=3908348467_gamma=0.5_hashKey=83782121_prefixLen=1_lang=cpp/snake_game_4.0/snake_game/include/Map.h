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
     * @param width Width of the map
     * @param height Height of the map
     */
    Map(int width = 20, int height = 20);

    /**
     * @brief Destroy the Map object
     */
    ~Map();

    /**
     * @brief Get the width of the map
     * 
     * @return int Width of the map
     */
    int getWidth() const;

    /**
     * @brief Get the height of the map
     * 
     * @return int Height of the map
     */
    int getHeight() const;

    /**
     * @brief Draw the game map
     * 
     * This method handles the rendering of the game map.
     * Implementation depends on the rendering system (terminal, graphics, etc.)
     */
    void draw() const;

private:
    // Map dimensions
    int width_;
    int height_;
};

#endif // MAP_H