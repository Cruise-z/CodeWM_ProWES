#ifndef MAP_H
#define MAP_H

#include <utility>

/**
 * @brief Represents a 2D position coordinate
 */
struct Position {
    int x;
    int y;
    
    // Default constructor
    Position() : x(0), y(0) {}
    
    // Parameterized constructor
    Position(int x, int y) : x(x), y(y) {}
};

/**
 * @brief Represents the game map and its boundaries
 * 
 * The Map class defines the game area boundaries and provides
 * functionality to validate positions within those boundaries.
 */
class Map {
public:
    /**
     * @brief Construct a new Map object
     * 
     * Initializes the game map with specified width and height.
     * 
     * @param width The width of the game map
     * @param height The height of the game map
     */
    Map(int width, int height);

    /**
     * @brief Destroy the Map object
     */
    ~Map();

    /**
     * @brief Check if a position is within the map boundaries
     * 
     * Validates whether the given position lies within the valid
     * game area defined by the map dimensions.
     * 
     * @param position The position to validate
     * @return true If the position is within boundaries
     * @return false If the position is outside boundaries
     */
    bool is_valid_position(const Position& position) const;

    /**
     * @brief Get the width of the map
     * 
     * @return int The width of the game map
     */
    int get_width() const;

    /**
     * @brief Get the height of the map
     * 
     * @return int The height of the game map
     */
    int get_height() const;

private:
    /// @brief Width of the game map
    int width_;
    
    /// @brief Height of the game map
    int height_;
};

#endif // MAP_H