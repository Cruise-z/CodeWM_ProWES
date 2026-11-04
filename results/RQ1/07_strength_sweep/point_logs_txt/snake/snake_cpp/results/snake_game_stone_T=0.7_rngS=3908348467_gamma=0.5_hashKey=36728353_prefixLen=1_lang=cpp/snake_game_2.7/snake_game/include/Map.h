#ifndef MAP_H
#define MAP_H

#include <cstdint>

class Map {
public:
    // Constructor
    Map();
    
    // Constructor with dimensions
    Map(uint16_t width, uint16_t height);
    
    // Destructor
    ~Map() = default;
    
    // Deleted copy constructor and assignment operator to prevent copying
    Map(const Map&) = delete;
    Map& operator=(const Map&) = delete;
    
    // Get the width of the map
    uint16_t getWidth() const;
    
    // Get the height of the map
    uint16_t getHeight() const;
    
    // Check if a point is within the map boundaries
    bool isWithinBounds(const Point& point) const;
    
    // Draw the map (placeholder for UI rendering)
    void draw() const;

private:
    // Width of the map
    uint16_t width_;
    
    // Height of the map
    uint16_t height_;
};

#endif // MAP_H