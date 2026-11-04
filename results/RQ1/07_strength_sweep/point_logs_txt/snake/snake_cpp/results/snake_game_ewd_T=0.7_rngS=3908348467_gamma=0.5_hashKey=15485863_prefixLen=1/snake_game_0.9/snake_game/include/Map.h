#ifndef MAP_H
#define MAP_H

#include <utility>

class Map {
private:
    int width;   // Width of the map
    int height;  // Height of the map

public:
    // Constructor initializes map with given dimensions
    explicit Map(int mapWidth = 20, int mapHeight = 20);
    
    // Destructor
    ~Map() = default;
    
    // Get the width of the map
    int getWidth() const;
    
    // Get the height of the map
    int getHeight() const;
    
    // Check if a given position is within the map boundaries
    bool isInBounds(int x, int y) const;
    
    // Check if a given position is valid (within map boundaries)
    bool isValidPosition(int x, int y) const;
    
    // Draw the map (placeholder for visualization)
    void draw() const;
    
    // Reset map to initial state
    void reset();
};

#endif // MAP_H