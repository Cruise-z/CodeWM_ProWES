#ifndef MAP_H
#define MAP_H

#include <utility>

/**
 * @brief Represents the game map and boundaries.
 * Handles map dimensions and drawing operations.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map object with specified dimensions.
     * @param width Width of the map in cells.
     * @param height Height of the map in cells.
     */
    Map(int width = 20, int height = 20);

    /**
     * @brief Gets the width of the map.
     * @return Width in cells.
     */
    int getWidth() const;

    /**
     * @brief Gets the height of the map.
     * @return Height in cells.
     */
    int getHeight() const;

    /**
     * @brief Checks if a given position is within the map boundaries.
     * @param position Position to check as a pair of integers (x, y).
     * @return True if position is within map boundaries, false otherwise.
     */
    bool isInBounds(const std::pair<int, int>& position) const;

    /**
     * @brief Draws the map (placeholder for future implementation).
     * This method could be used to render the map to console or graphics.
     */
    void draw() const;

private:
    int width_;   ///< Width of the map in cells
    int height_;  ///< Height of the map in cells
};

#endif // MAP_H