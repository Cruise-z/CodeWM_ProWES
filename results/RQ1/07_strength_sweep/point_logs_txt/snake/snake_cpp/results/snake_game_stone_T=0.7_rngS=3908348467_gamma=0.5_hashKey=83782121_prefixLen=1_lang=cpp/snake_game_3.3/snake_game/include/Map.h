#ifndef MAP_H
#define MAP_H

/**
 * @brief Represents the game map/boundary
 * 
 * This class manages the game map dimensions and provides
 * functionality for drawing the map boundaries.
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
     * @return int The width of the map
     */
    int getWidth() const;

    /**
     * @brief Get the height of the map
     * 
     * @return int The height of the map
     */
    int getHeight() const;

    /**
     * @brief Draw the map boundaries
     * 
     * This method would typically output the map to console or
     * render it visually depending on the implementation.
     */
    void draw() const;

private:
    // Map dimensions
    int width_;
    int height_;
};

#endif // MAP_H