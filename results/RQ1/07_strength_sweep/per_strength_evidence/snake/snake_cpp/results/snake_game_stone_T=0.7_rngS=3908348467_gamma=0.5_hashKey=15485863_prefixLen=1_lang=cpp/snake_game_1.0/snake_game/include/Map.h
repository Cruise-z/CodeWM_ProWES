#ifndef MAP_H
#define MAP_H

#include <utility>

class Map {
private:
    std::pair<int, int> dimensions;  // width, height

public:
    Map(int width = 20, int height = 20);
    ~Map() = default;
    
    // Draw the game map (can be extended for visualization)
    void draw() const;
    
    // Get map dimensions
    std::pair<int, int> getDimensions() const;
    
    // Check if position is within map boundaries
    bool isWithinBounds(int x, int y) const;
    
    // Check if position is valid (within bounds and not occupied by snake)
    bool isValidPosition(int x, int y) const;
};

#endif // MAP_H