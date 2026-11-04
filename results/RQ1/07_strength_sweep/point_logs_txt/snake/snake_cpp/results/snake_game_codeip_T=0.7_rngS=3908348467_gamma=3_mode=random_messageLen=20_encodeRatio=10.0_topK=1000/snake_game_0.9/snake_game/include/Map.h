#ifndef MAP_H
#define MAP_H

#include <utility>

// Forward declaration to avoid circular dependencies
struct Position {
    int x;
    int y;
    
    bool operator==(const Position& other) const {
        return x == other.x && y == other.y;
    }
};

class Map {
private:
    int width_;
    int height_;

public:
    // Constructor to initialize map dimensions
    explicit Map(int width = 20, int height = 20);
    ~Map() = default;
    
    // Get map width
    int getWidth() const;
    
    // Get map height
    int getHeight() const;
    
    // Check if a position is within map boundaries
    bool isValidPosition(const Position& position) const;
    
    // Draw the map (placeholder for rendering logic)
    void draw() const;
};

#endif // MAP_H