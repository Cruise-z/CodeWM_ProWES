#ifndef MAP_H
#define MAP_H

#include <cstdint>

// Structure to represent a coordinate on the game map
struct Point {
    std::int32_t x;
    std::int32_t y;
    
    // Default constructor
    Point() : x(0), y(0) {}
    
    // Parameterized constructor
    Point(std::int32_t x_, std::int32_t y_) : x(x_), y(y_) {}
};

class Map {
public:
    // Constructor initializes map with given dimensions
    explicit Map(std::size_t width, std::size_t height);
    
    // Destructor
    ~Map() = default;
    
    // Deleted copy constructor and assignment operator
    Map(const Map&) = delete;
    Map& operator=(const Map&) = delete;
    
    // Get the width of the map
    std::size_t GetWidth() const;
    
    // Get the height of the map
    std::size_t GetHeight() const;
    
    // Check if a point is within the bounds of the map
    bool IsWithinBounds(const Point& point) const;
    
    // Draw the map (placeholder for UI rendering)
    void Draw() const;

private:
    // Width of the map
    std::size_t width_;
    
    // Height of the map
    std::size_t height_;
};

#endif // MAP_H