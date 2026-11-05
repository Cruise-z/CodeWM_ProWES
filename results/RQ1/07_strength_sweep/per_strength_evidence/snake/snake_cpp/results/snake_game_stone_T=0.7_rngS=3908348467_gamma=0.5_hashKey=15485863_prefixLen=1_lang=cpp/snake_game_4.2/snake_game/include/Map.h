#ifndef MAP_H
#define MAP_H

#include <cstdint>

// Structure to represent a position on the game grid
struct Position {
    std::int32_t x;
    std::int32_t y;
    
    // Default constructor
    Position() : x(0), y(0) {}
    
    // Parameterized constructor
    Position(std::int32_t x_, std::int32_t y_) : x(x_), y(y_) {}
    
    // Equality operator for comparing positions
    bool operator==(const Position& other) const {
        return x == other.x && y == other.y;
    }
};

class Map {
public:
    // Constructor initializes the map with given dimensions
    explicit Map(std::int32_t width, std::int32_t height);
    
    // Destructor
    ~Map() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    Map(const Map&) = delete;
    Map& operator=(const Map&) = delete;
    
    // Get the width of the map
    std::int32_t getWidth() const;
    
    // Get the height of the map
    std::int32_t getHeight() const;
    
    // Check if a position is within the bounds of the map
    bool isInBounds(const Position& pos) const;
    
    // Draw the map (placeholder for UI rendering)
    void draw() const;

private:
    // Width of the map
    std::int32_t width_;
    
    // Height of the map
    std::int32_t height_;
};

#endif // MAP_H