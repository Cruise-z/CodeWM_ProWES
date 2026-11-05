#ifndef MAP_H
#define MAP_H

#include <cstdint>

// Structure to represent a coordinate position
struct Position {
    std::int32_t x;
    std::int32_t y;
    
    // Default constructor
    Position() : x(0), y(0) {}
    
    // Parameterized constructor
    Position(std::int32_t x, std::int32_t y) : x(x), y(y) {}
    
    // Equality operator for comparing positions
    bool operator==(const Position& other) const {
        return x == other.x && y == other.y;
    }
};

class Map {
public:
    // Constructor initializes the map with specified width and height
    explicit Map(std::int32_t width = 20, std::int32_t height = 20);
    
    // Destructor
    ~Map() = default;
    
    // Get the width of the map
    std::int32_t getWidth() const;
    
    // Get the height of the map
    std::int32_t getHeight() const;
    
    // Check if a position is within the bounds of the map
    bool isWithinBounds(const Position& position) const;
    
    // Check if a position is occupied by the snake
    bool isOccupiedBySnake(const Position& position, const std::vector<Position>& snake_segments) const;

private:
    // Width of the map
    std::int32_t width_;
    
    // Height of the map
    std::int32_t height_;
};

#endif // MAP_H