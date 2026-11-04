#ifndef MAP_H
#define MAP_H

#include <cstdint>

// Forward declaration to avoid circular dependency
struct Position;

class Map {
public:
    // Constructor initializes map with given dimensions
    Map(std::int32_t width, std::int32_t height);
    
    // Destructor
    ~Map() = default;
    
    // Deleted copy constructor and assignment operator to prevent copying
    Map(const Map&) = delete;
    Map& operator=(const Map&) = delete;
    
    // Check if a position is within the map boundaries
    bool isValidPosition(const Position& position) const;
    
    // Get the width of the map
    std::int32_t getWidth() const;
    
    // Get the height of the map
    std::int32_t getHeight() const;
    
    // Draw the map (placeholder for rendering functionality)
    void draw() const;

private:
    // Width of the map
    std::int32_t width_;
    
    // Height of the map
    std::int32_t height_;
};

#endif // MAP_H