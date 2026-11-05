#ifndef MAP_H
#define MAP_H

#include <cstdint>

/**
 * @brief Game map class
 * 
 * This class represents the game map, defining its boundaries
 * and providing functionality for drawing the map.
 */
class Map {
public:
    /**
     * @brief Construct a new Map object
     * 
     * Initializes the game map with specified dimensions.
     * 
     * @param width Width of the game map
     * @param height Height of the game map
     */
    Map(std::int32_t width, std::int32_t height);

    /**
     * @brief Get the width of the game map
     * 
     * @return Width of the map
     */
    std::int32_t getWidth() const;

    /**
     * @brief Get the height of the game map
     * 
     * @return Height of the map
     */
    std::int32_t getHeight() const;

    /**
     * @brief Draw the game map
     * 
     * Renders the game map to the console or other output device.
     * This is a simple implementation that prints a border around the map.
     */
    void draw() const;

    /**
     * @brief Check if a position is within the map boundaries
     * 
     * @param x X coordinate to check
     * @param y Y coordinate to check
     * @return true if position is within map boundaries
     * @return false if position is outside map boundaries
     */
    bool isInBounds(std::int32_t x, std::int32_t y) const;

private:
    /// Width of the game map
    std::int32_t width_;
    
    /// Height of the game map
    std::int32_t height_;
};

#endif // MAP_H