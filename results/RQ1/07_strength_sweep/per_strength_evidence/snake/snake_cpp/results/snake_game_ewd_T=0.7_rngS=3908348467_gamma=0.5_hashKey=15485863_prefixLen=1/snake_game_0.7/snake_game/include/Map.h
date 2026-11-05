#ifndef MAP_H
#define MAP_H

#include <utility>
#include <vector>

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class manages the game arena, including its dimensions
 * and boundary checking logic for game entities.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map object with default dimensions.
     * 
     * Creates a map with standard dimensions of 20x20 cells.
     */
    Map();

    /**
     * @brief Constructs a new Map object with specified dimensions.
     * 
     * @param width The width of the map in cells.
     * @param height The height of the map in cells.
     */
    Map(int width, int height);

    /**
     * @brief Gets the width of the map.
     * 
     * @return int The width of the map in cells.
     */
    int getWidth() const;

    /**
     * @brief Gets the height of the map.
     * 
     * @return int The height of the map in cells.
     */
    int getHeight() const;

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * @param position The position to check.
     * @return bool True if the position is within the map, false otherwise.
     */
    bool isWithinBounds(const std::pair<int, int>& position) const;

    /**
     * @brief Checks if a given position collides with the map boundaries.
     * 
     * @param position The position to check.
     * @return bool True if the position is outside the map boundaries, false otherwise.
     */
    bool isOutOfBounds(const std::pair<int, int>& position) const;

    /**
     * @brief Draws the map representation.
     * 
     * This method could be used to render the map visually or log its state.
     * For now, it's a placeholder that can be extended for visualization.
     */
    void draw() const;

private:
    int width_;  ///< Width of the map in cells
    int height_; ///< Height of the map in cells
    static const int DEFAULT_WIDTH;  ///< Default map width
    static const int DEFAULT_HEIGHT; ///< Default map height
};

#endif // MAP_H