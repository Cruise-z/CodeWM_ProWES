#ifndef MAP_H
#define MAP_H

#include <utility>

// Type alias for map coordinates
using Position = std::pair<int, int>;

// Map class represents the game map and its boundaries
class Map {
public:
    // Constructor initializes the map with given width and height
    Map(int width, int height);
    
    // Get the width of the map
    int get_width() const;
    
    // Get the height of the map
    int get_height() const;
    
    // Check if a given position is within the map boundaries
    bool is_valid_position(const Position& pos) const;
    
    // Check if a given position is occupied by the snake
    bool is_snake_position(const Position& pos) const;
    
    // Check if a given position is occupied by food
    bool is_food_position(const Position& pos) const;

private:
    // Width of the map
    int width_;
    
    // Height of the map
    int height_;
};

#endif // MAP_H