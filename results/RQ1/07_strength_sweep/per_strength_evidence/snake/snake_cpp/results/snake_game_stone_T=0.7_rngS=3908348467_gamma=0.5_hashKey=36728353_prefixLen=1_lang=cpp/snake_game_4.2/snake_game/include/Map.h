#ifndef MAP_H
#define MAP_H

#include <vector>
#include <cstdint>

// Structure to represent a coordinate point
struct Point {
    int x;
    int y;
    
    // Default constructor
    Point() : x(0), y(0) {}
    
    // Parameterized constructor
    Point(int x, int y) : x(x), y(y) {}
    
    // Equality operator
    bool operator==(const Point& other) const {
        return x == other.x && y == other.y;
    }
};

class Map {
public:
    // Constructor
    Map(int width, int height);
    
    // Destructor
    ~Map() = default;
    
    // Deleted copy constructor and assignment operator
    Map(const Map&) = delete;
    Map& operator=(const Map&) = delete;
    
    // Getters
    int getWidth() const;
    int getHeight() const;
    
    // Check if a point is within the map boundaries
    bool isValidPosition(const Point& position) const;
    
    // Check if a point is at the boundary of the map
    bool isOnBoundary(const Point& position) const;
    
    // Draw the map (for visualization purposes)
    void draw() const;

private:
    // Map dimensions
    int width_;
    int height_;
    
    // Map data structure (could be extended for more complex maps)
    std::vector<std::vector<char>> grid_;
};

#endif // MAP_H