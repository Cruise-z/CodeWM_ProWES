#ifndef MAP_H
#define MAP_H

#include <vector>
#include <utility>

// Forward declaration to avoid circular dependency
struct Position;

class Map {
public:
    // Constructor that initializes the map with given dimensions
    explicit Map(int width, int height);
    
    // Destructor
    ~Map() = default;
    
    // Get the width of the map
    int getWidth() const;
    
    // Get the height of the map
    int getHeight() const;
    
    // Check if a position is within the map boundaries
    bool isWithinBounds(const Position& pos) const;
    
    // Draw the map (for visualization purposes)
    void draw() const;
    
    // Get the position of the map's top-left corner
    Position getTopLeftCorner() const;
    
    // Get the position of the map's bottom-right corner
    Position getBottomRightCorner() const;

private:
    int width_;   // Width of the map
    int height_;  // Height of the map
    
    // Helper function to validate dimensions
    void validateDimensions() const;
};

// Position structure to represent coordinates
struct Position {
    int x;
    int y;
    
    // Default constructor
    Position() : x(0), y(0) {}
    
    // Parameterized constructor
    Position(int x, int y) : x(x), y(y) {}
    
    // Equality operator for comparison
    bool operator==(const Position& other) const {
        return x == other.x && y == other.y;
    }
};

#endif // MAP_H