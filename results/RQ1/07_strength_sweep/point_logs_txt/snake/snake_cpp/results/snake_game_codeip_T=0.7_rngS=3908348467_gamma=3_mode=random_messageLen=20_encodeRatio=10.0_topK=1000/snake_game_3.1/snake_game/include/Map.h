#ifndef MAP_H
#define MAP_H

#include <utility>

/**
 * @brief Represents a position on the game grid
 */
struct Position {
    int x;
    int y;
};

/**
 * @brief Game map that defines boundaries and valid positions
 * 
 * The Map class manages the game grid boundaries and provides
 * functionality to validate positions within the map. It defines
 * the playable area of the game.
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
     * @brief Destroy the Map object
     */
    ~Map();

    /**
     * @brief Check if a given position is within the map boundaries
     * 
     * @param pos Position to check
     * @return true if position is valid (within boundaries), false otherwise
     */
    bool is_valid_position(const Position& pos) const;

    /**
     * @brief Get the width of the map
     * 
     * @return Width of the game map
     */
    int get_width() const;

    /**
     * @brief Get the height of the map
     * 
     * @return Height of the game map
     */
    int get_height() const;

private:
    // Map dimensions
    int width_;   // Width of the game map
    int height_;  // Height of the game map
};

#endif // MAP_H