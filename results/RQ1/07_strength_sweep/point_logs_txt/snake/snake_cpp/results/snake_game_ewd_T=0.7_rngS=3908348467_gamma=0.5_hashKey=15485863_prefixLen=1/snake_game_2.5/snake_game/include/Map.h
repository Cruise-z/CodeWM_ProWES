#ifndef MAP_H
#define MAP_H

#include <cstdint>

// Forward declaration to avoid circular dependency
class Snake;

class Map {
public:
    // Constructor initializes map with given dimensions
    explicit Map(std::int32_t width, std::int32_t height);
    
    // Destructor
    ~Map() = default;
    
    // Deleted copy constructor and assignment operator
    Map(const Map&) = delete;
    Map& operator=(const Map&) = delete;
    
    // Draw the map (placeholder for UI rendering)
    void draw() const;
    
    // Get the width of the map
    std::int32_t getWidth() const;
    
    // Get the height of the map
    std::int32_t getHeight() const;
    
    // Check if a point is within the map boundaries
    bool isInBounds(const Snake& snake) const;
    
    // Check if a point is within the map boundaries
    bool isInBounds(const std::int32_t x, const std::int32_t y) const;

private:
    // Width of the map
    std::int32_t width_;
    
    // Height of the map
    std::int32_t height_;
};

#endif // MAP_H