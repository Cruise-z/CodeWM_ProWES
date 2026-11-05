#ifndef MAP_H
#define MAP_H

/**
 * @brief Represents a position on the game map.
 */
struct Position {
    int x;
    int y;
    
    /**
     * @brief Default constructor initializes position to (0, 0).
     */
    Position() : x(0), y(0) {}
    
    /**
     * @brief Constructor with explicit coordinates.
     * @param x X coordinate
     * @param y Y coordinate
     */
    Position(int x, int y) : x(x), y(y) {}
};

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The map defines the playing area where the snake moves and interacts with food.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance with specified dimensions.
     * @param width Width of the map
     * @param height Height of the map
     */
    Map(int width, int height);

    /**
     * @brief Checks if a given position is within the map boundaries.
     * @param position Position to check
     * @return True if position is valid, false otherwise
     */
    bool IsValidPosition(const Position& position) const;

    /**
     * @brief Gets the width of the map.
     * @return Width of the map
     */
    int GetWidth() const;

    /**
     * @brief Gets the height of the map.
     * @return Height of the map
     */
    int GetHeight() const;

private:
    int width_;   ///< Width of the map
    int height_;  ///< Height of the map
};

#endif // MAP_H