#ifndef MAP_H
#define MAP_H

#include <cstdint>

// Structure to represent a position on the game grid
struct Position {
    int16_t x;
    int16_t y;
};

class Map {
public:
    // Constructor initializes the map with given width and height
    Map(uint16_t width = 20, uint16_t height = 20);
    
    // Delete copy constructor and assignment operator to prevent copying
    Map(const Map&) = delete;
    Map& operator=(const Map&) = delete;
    
    // Get the width of the map
    uint16_t get_width() const;
    
    // Get the height of the map
    uint16_t get_height() const;
    
    // Check if a position is within the boundaries of the map
    bool is_within_bounds(Position pos) const;

private:
    // Width of the game map
    uint16_t width_;
    
    // Height of the game map
    uint16_t height_;
};

#endif // MAP_H