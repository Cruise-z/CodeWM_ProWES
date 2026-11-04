#ifndef MAP_H
#define MAP_H

#include <cstdint>

/**
 * @brief Position struct to represent coordinates
 */
struct Position {
    int x;
    int y;
    
    /**
     * @brief Constructor for Position
     * @param x X coordinate
     * @param y Y coordinate
     */
    Position(int x = 0, int y = 0) : x(x), y(y) {}
};

/**
 * @brief Game map class
 * 
 * This class represents the game map, handling its dimensions
 * and boundary checking for game elements.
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
    Map(std::uint32_t width = 20, std::uint32_t height = 20);

    /**
     * @brief Get the width of the game map
     * 
     * @return Width of the map
     */
    std::uint32_t getWidth() const;

    /**
     * @brief Get the height of the game map
     * 
     * @return Height of the map
     */
    std::uint32_t getHeight() const;

    /**
     * @brief Check if a position is within the map boundaries
     * 
     * @param position Position to check
     * @return true if position is within map boundaries, false otherwise
     */
    bool isInBounds(const Position& position) const;

    /**
     * @brief Check if a position is valid (within map boundaries and not occupied)
     * 
     * @param position Position to check
     * @return true if position is valid, false otherwise
     */
    bool isValidPosition(const Position& position) const;

private:
    /// Width of the game map
    std::uint32_t width_;
    
    /// Height of the game map
    std::uint32_t height_;
};

#endif // MAP_H