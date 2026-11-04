#ifndef MAP_H
#define MAP_H

#include <utility>

class Map {
public:
    // Constructor initializes map with specified dimensions
    Map(int width = 20, int height = 20);
    
    // Deleted copy constructor and assignment operator
    Map(const Map&) = delete;
    Map& operator=(const Map&) = delete;
    
    // Get the width of the map
    int getWidth() const;
    
    // Get the height of the map
    int getHeight() const;
    
    // Check if the given position is within the map boundaries
    bool isValidPosition(std::pair<int, int> position) const;
    
    // Check if the given position is at a boundary
    bool isOnBoundary(std::pair<int, int> position) const;
    
    // Draw the map (placeholder for rendering logic)
    void draw() const;

private:
    // Width of the map
    int width_;
    
    // Height of the map
    int height_;
};

#endif // MAP_H