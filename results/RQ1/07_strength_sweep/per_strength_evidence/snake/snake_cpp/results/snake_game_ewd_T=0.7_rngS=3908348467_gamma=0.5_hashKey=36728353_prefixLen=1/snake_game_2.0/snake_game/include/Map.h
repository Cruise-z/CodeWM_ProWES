#ifndef MAP_H
#define MAP_H

#include <cstdint>

// Structure to represent a coordinate point
struct Point {
    std::int32_t x;
    std::int32_t y;
    
    // Default constructor
    Point() : x(0), y(0) {}
    
    // Parameterized constructor
    Point(std::int32_t x, std::int32_t y) : x(x), y(y) {}
    
    // Equality operator
    bool operator==(const Point& other) const {
        return x == other.x && y == other.y;
    }
};

class Map {
public:
    // Constructor initializes map with specified width and height
    explicit Map(std::int32_t width = 20, std::int32_t height = 20);
    
    // Destructor
    ~Map() = default;
    
    // Get the width of the map
    std::int32_t getWidth() const;
    
    // Get the height of the map
    std::int32_t getHeight() const;
    
    // Check if a point is within the map boundaries
    bool isWithinBounds(const Point& point) const;
    
    // Check if a point is occupied by the snake
    bool isOccupied(const Point& point) const;

private:
    // Width of the map
    std::int32_t width_;
    
    // Height of the map
    std::int32_t height_;
};

#endif // MAP_H