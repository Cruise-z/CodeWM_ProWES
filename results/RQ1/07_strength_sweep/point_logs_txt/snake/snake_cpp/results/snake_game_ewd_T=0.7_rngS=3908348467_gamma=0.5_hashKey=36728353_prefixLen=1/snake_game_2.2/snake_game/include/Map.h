#ifndef MAP_H
#define MAP_H

#include <cstdint>

/**
 * @brief Represents the game map boundaries.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map object with specified dimensions.
     * @param width Width of the map.
     * @param height Height of the map.
     */
    Map(uint16_t width, uint16_t height);

    /**
     * @brief Draws the game map.
     */
    void draw() const;

    /**
     * @brief Gets the width of the map.
     * @return Width of the map.
     */
    uint16_t getWidth() const;

    /**
     * @brief Gets the height of the map.
     * @return Height of the map.
     */
    uint16_t getHeight() const;

    /**
     * @brief Checks if a given point is within the map boundaries.
     * @param x X coordinate to check.
     * @param y Y coordinate to check.
     * @return True if point is within boundaries, false otherwise.
     */
    bool isInBounds(int16_t x, int16_t y) const;

    /**
     * @brief Checks if a given point is within the map boundaries.
     * @param point Point to check.
     * @return True if point is within boundaries, false otherwise.
     */
    bool isInBounds(const Point& point) const;

private:
    uint16_t width_;   ///< Width of the map
    uint16_t height_;  ///< Height of the map
};

#endif // MAP_H