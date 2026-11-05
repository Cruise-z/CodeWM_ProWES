#ifndef MAP_H
#define MAP_H

#include <utility>

/**
 * @brief Represents the game map and its boundaries.
 * 
 * Handles map dimensions and provides functionality for drawing the game area.
 */
class Map {
public:
    /**
     * @brief Default constructor for Map.
     * 
     * Initializes the map with default dimensions.
     */
    Map();

    /**
     * @brief Get the width of the game map.
     * 
     * @return Width of the map in cells.
     */
    int getWidth() const;

    /**
     * @brief Get the height of the game map.
     * 
     * @return Height of the map in cells.
     */
    int getHeight() const;

    /**
     * @brief Check if a given position is within the map boundaries.
     * 
     * @param position Pair representing (x, y) coordinates to check.
     * @return True if position is within map boundaries, false otherwise.
     */
    bool isInBounds(const std::pair<int, int>& position) const;

    /**
     * @brief Draw the game map.
     * 
     * This method would typically handle rendering the map to the display.
     * For now, it serves as a placeholder for drawing functionality.
     */
    void draw() const;

private:
    /**
     * @brief Width of the game map in cells.
     */
    static constexpr int kDefaultWidth = 20;

    /**
     * @brief Height of the game map in cells.
     */
    static constexpr int kDefaultHeight = 20;

    /**
     * @brief Width of the map.
     */
    int width_;

    /**
     * @brief Height of the map.
     */
    int height_;
};

#endif // MAP_H