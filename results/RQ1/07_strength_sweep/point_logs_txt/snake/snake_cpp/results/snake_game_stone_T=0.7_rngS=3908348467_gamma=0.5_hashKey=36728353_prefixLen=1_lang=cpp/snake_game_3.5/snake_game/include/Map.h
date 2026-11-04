#ifndef MAP_H
#define MAP_H

#include <cstdint>

struct Position;

class Map {
public:
    /**
     * Constructs a new game map with specified width and height
     * @param width The width of the map
     * @param height The height of the map
     */
    explicit Map(uint16_t width, uint16_t height);
    
    ~Map() = default;
    
    // Deleted copy constructor and assignment operator
    Map(const Map&) = delete;
    Map& operator=(const Map&) = delete;
    
    /**
     * Gets the width of the map
     * @return The width of the map
     */
    uint16_t getWidth() const;
    
    /**
     * Gets the height of the map
     * @return The height of the map
     */
    uint16_t getHeight() const;
    
    /**
     * Checks if a given position is within the bounds of the map
     * @param position The position to check
     * @return True if the position is within bounds, false otherwise
     */
    bool isWithinBounds(const Position& position) const;
    
    /**
     * Checks if a given position is occupied by the snake or food
     * @param position The position to check
     * @return True if the position is occupied, false otherwise
     */
    bool isOccupied(const Position& position) const;

private:
    uint16_t width_;
    uint16_t height_;
};

#endif // MAP_H