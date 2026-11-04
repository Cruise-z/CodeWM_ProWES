#ifndef MAP_H
#define MAP_H

#include <utility>

// Forward declaration of Position type
using Position = std::pair<int, int>;

/**
 * @brief Represents the game map and its boundaries
 * 
 * This class manages the game map dimensions and provides functionality
 * to validate positions within the map boundaries.
 */
class Map {
public:
    /**
     * @brief Construct a new Map object with specified dimensions
     * 
     * @param width Width of the game map
     * @param height Height of the game map
     */
    Map(int width, int height);

    /**
     * @brief Get the width of the game map
     * 
     * @return int The width of the map
     */
    int get_width() const;

    /**
     * @brief Get the height of the game map
     * 
     * @return int The height of the map
     */
    int get_height() const;

    /**
     * @brief Check if a given position is valid (within map boundaries)
     * 
     * @param position The position to check
     * @return true if position is within map boundaries
     * @return false if position is outside map boundaries
     */
    bool is_valid_position(const Position& position) const;

private:
    /// @brief Width of the game map
    int width_;
    
    /// @brief Height of the game map
    int height_;
};

#endif // MAP_H