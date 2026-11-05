#ifndef MAP_H
#define MAP_H

#include <cstdint>

// Structure to represent a position on the game grid
struct Position {
    int32_t x;
    int32_t y;
};

class Map {
public:
    // Constructor initializes the map with given dimensions
    explicit Map(int32_t width = 20, int32_t height = 20);
    
    // Default destructor
    ~Map() = default;
    
    // Get the width of the map
    int32_t get_width() const;
    
    // Get the height of the map
    int32_t get_height() const;
    
    // Check if a position is within the bounds of the map
    bool is_within_bounds(const Position& position) const;

private:
    // Width of the map
    int32_t width_;
    
    // Height of the map
    int32_t height_;
};

#endif // MAP_H