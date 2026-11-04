#ifndef MAP_H
#define MAP_H

#include <vector>
#include <iostream>

// Forward declaration to avoid circular dependency
struct Position;

class Map {
public:
    // Default map size
    static constexpr int DEFAULT_WIDTH = 20;
    static constexpr int DEFAULT_HEIGHT = 20;
    
    // Constructor with default size
    explicit Map(int width = DEFAULT_WIDTH, int height = DEFAULT_HEIGHT);
    ~Map() = default;
    
    // Get map dimensions
    int get_width() const;
    int get_height() const;
    
    // Check if position is within map boundaries
    bool is_valid_position(const Position& pos) const;
    
    // Draw the map (for visualization purposes)
    void draw() const;

private:
    int width_;
    int height_;
    
    // Helper method to check if position is valid
    bool is_valid_coordinates(int x, int y) const;
};

#endif // MAP_H