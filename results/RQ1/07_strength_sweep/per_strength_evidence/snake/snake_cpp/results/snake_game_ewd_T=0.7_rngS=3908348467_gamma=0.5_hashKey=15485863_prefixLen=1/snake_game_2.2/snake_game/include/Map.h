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
    Map(std::int32_t width = 20, std::int32_t height = 20);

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
     * @brief Check if a position is within the map boundaries
     * 
     * @param x X coordinate to check
     * @param y Y coordinate to check
     * @return true if position is within map boundaries, false otherwise
     */
    bool isInBounds(std::int32_t x, std::int32_t y) const;

    /**
     * @brief Draw the game map
     * 
     * This method renders the game map, typically for display purposes.
     * In a headless environment, this might be a no-op or log output.
     */
    void draw() const;

private:
    /// Width of the game map
    std::int32_t width_;
    
    /// Height of the game map
    std::int32_t height_;
};

#endif // MAP_H