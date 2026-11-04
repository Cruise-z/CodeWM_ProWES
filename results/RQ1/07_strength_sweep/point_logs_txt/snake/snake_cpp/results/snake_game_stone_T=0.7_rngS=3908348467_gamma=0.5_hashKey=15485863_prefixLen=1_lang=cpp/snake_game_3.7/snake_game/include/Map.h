#ifndef MAP_H
#define MAP_H

#include <cstdint>

class Map {
public:
    // Constructor initializes the map with given dimensions
    Map(std::int32_t width, std::int32_t height);
    
    // Destructor
    ~Map() = default;
    
    // Deleted copy constructor and assignment operator
    Map(const Map&) = delete;
    Map& operator=(const Map&) = delete;
    
    // Draw the map (implementation would depend on the display system)
    void draw() const;
    
    // Get the width of the map
    std::int32_t getWidth() const;
    
    // Get the height of the map
    std::int32_t getHeight() const;
    
    // Check if a position is within the map boundaries
    bool isInBounds(const Position& position) const;

private:
    // Width of the map
    std::int32_t width_;
    
    // Height of the map
    std::int32_t height_;
};

#endif // MAP_H