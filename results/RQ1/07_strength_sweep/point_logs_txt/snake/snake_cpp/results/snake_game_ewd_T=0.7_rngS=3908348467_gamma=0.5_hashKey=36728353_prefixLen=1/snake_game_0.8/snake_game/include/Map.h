#ifndef MAP_H
#define MAP_H

#include <utility>

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class manages the game grid dimensions and provides
 * functionality for checking if positions are within the map boundaries.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance.
     * 
     * Initializes the map with default dimensions.
     */
    Map();

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * @param position The coordinates to check.
     * @return True if the position is within the map, false otherwise.
     */
    bool isInBounds(std::pair<int, int> position) const;

    /**
     * @brief Gets the width of the map.
     * 
     * @return The width of the game map.
     */
    int getWidth() const;

    /**
     * @brief Gets the height of the map.
     * 
     * @return The height of the game map.
     */
    int getHeight() const;

private:
    static constexpr int default_width_ = 20;   ///< Default width of the game map
    static constexpr int default_height_ = 20;  ///< Default height of the game map
    int width_;                                 ///< Width of the game map
    int height_;                                ///< Height of the game map
};

#endif // MAP_H