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
    // Constructor initializes the map with given width and height
    explicit Map(uint32_t width = 20, uint32_t height = 20);
    
    // Destructor
    ~Map() = default;
    
    // Deleted copy constructor and assignment operator
    Map(const Map&) = delete;
    Map& operator=(const Map&) = delete;
    
    // Get the width of the map
    uint32_t get_width() const;
    
    // Get the height of the map
    uint32_t get_height() const;
    
    // Check if a position is within the bounds of the map
    bool is_valid_position(const Position& pos) const;
    
    // Check if a position is occupied by the snake or food
    bool is_occupied(const Position& pos) const;

private:
    // Width of the map
    uint32_t width_;
    
    // Height of the map
    uint32_t height_;
};

#endif // MAP_H