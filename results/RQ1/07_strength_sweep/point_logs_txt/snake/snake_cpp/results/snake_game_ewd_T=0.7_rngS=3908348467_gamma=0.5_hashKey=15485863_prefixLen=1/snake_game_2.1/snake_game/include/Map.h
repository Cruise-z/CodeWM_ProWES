#ifndef MAP_H
#define MAP_H

/**
 * @brief Game map class
 * 
 * This class represents the game map, defining boundaries and providing
 * methods for drawing the map.
 */
class Map {
public:
    /**
     * @brief Construct a new Map object
     * @param width Width of the map
     * @param height Height of the map
     */
    Map(int width = 20, int height = 20);

    /**
     * @brief Get the width of the map
     * @return Width of the map
     */
    int getWidth() const;

    /**
     * @brief Get the height of the map
     * @return Height of the map
     */
    int getHeight() const;

    /**
     * @brief Draw the game map
     * 
     * This method draws the game map to the console or other output device.
     * Implementation details are left to the concrete implementation.
     */
    void draw() const;

    /**
     * @brief Check if a position is within the map boundaries
     * @param pos Position to check
     * @return True if position is within boundaries, false otherwise
     */
    bool isInBounds(const Position& pos) const;

private:
    // Map dimensions
    int width_;
    int height_;
};

#endif // MAP_H