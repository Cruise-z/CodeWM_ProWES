#ifndef MAP_H
#define MAP_H

#include <utility>

/**
 * @brief Game map/entity class
 * 
 * Manages the game map boundaries and position validation.
 */
class Map {
public:
    /**
     * @brief Construct a new Map object
     * 
     * Initializes the game map with specified width and height.
     * 
     * @param width Width of the game map
     * @param height Height of the game map
     */
    Map(int width = 20, int height = 20);

    /**
     * @brief Check if a position is valid within the map boundaries
     * 
     * @param position Position to validate
     * @return true if position is within map boundaries
     * @return false otherwise
     */
    bool IsValidPosition(const std::pair<int, int>& position) const;

    /**
     * @brief Get the width of the game map
     * 
     * @return int representing the map width
     */
    int GetWidth() const;

    /**
     * @brief Get the height of the game map
     * 
     * @return int representing the map height
     */
    int GetHeight() const;

private:
    int width_;   ///< Width of the game map
    int height_;  ///< Height of the game map
};

#endif // MAP_H