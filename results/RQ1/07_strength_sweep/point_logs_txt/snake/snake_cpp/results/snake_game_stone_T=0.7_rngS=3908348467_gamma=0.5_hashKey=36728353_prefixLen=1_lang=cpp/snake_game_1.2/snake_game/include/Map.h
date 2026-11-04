#ifndef MAP_H
#define MAP_H

#include <cstdint>

struct Position {
    int16_t x;
    int16_t y;
    
    bool operator==(const Position& other) const {
        return x == other.x && y == other.y;
    }
};

class Map {
public:
    /**
     * Constructs a map with specified width and height
     * @param width Width of the map
     * @param height Height of the map
     */
    explicit Map(uint16_t width, uint16_t height);
    ~Map() = default;
    
    // Deleted copy constructor and assignment operator
    Map(const Map&) = delete;
    Map& operator=(const Map&) = delete;
    
    /**
     * Gets the width of the map
     * @return Width of the map
     */
    uint16_t getWidth() const;
    
    /**
     * Gets the height of the map
     * @return Height of the map
     */
    uint16_t getHeight() const;
    
    /**
     * Checks if a position is within the map boundaries
     * @param pos Position to check
     * @return True if position is valid, false otherwise
     */
    bool isValidPosition(const Position& pos) const;
    
    /**
     * Draws the map (placeholder for rendering logic)
     */
    void draw() const;

private:
    uint16_t width_;
    uint16_t height_;
};

#endif // MAP_H