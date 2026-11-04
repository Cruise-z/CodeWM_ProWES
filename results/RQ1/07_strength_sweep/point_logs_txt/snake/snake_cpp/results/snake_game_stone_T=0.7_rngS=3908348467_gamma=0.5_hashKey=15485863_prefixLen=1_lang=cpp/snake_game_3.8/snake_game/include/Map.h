#ifndef MAP_H
#define MAP_H

#include <vector>
#include <utility>

// Structure to represent a position on the game grid
struct Position {
    int x;
    int y;
    
    // Default constructor
    Position() : x(0), y(0) {}
    
    // Parameterized constructor
    Position(int x, int y) : x(x), y(y) {}
};

class Map {
public:
    // Constructor initializes map with given dimensions
    Map(int width, int height);
    
    // Draw the map (placeholder for actual rendering logic)
    void draw() const;
    
    // Get map width
    int getWidth() const;
    
    // Get map height
    int getHeight() const;
    
    // Check if a position is within map boundaries
    bool isInBounds(const Position& pos) const;
    
    // Check if a position is occupied by the snake
    bool isSnakePosition(const Position& pos) const;
    
    // Check if a position is occupied by food
    bool isFoodPosition(const Position& pos) const;

private:
    // Map dimensions
    int width_;
    int height_;
    
    // Map data structure (could be extended for more complex maps)
    std::vector<std::vector<char>> grid_;
};

#endif // MAP_H