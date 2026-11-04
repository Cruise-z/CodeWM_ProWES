#ifndef MAP_H
#define MAP_H

// Structure to represent a position on the map
struct Position {
    int x;
    int y;
};

class Map {
public:
    // Constructor initializes the map with given dimensions
    explicit Map(int width, int height);
    
    // Get the width of the map
    int get_width() const;
    
    // Get the height of the map
    int get_height() const;
    
    // Check if a position is within the bounds of the map
    bool is_valid_position(const Position& pos) const;
    
    // Check if a position is occupied by the snake
    bool is_snake_position(const Position& pos) const;
    
    // Check if a position is occupied by food
    bool is_food_position(const Position& pos) const;

private:
    // Width of the map
    int width_;
    
    // Height of the map
    int height_;
};

#endif // MAP_H