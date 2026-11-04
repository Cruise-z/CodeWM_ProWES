#ifndef MAP_H
#define MAP_H

#include <utility>

class Map {
public:
    // Constructor initializes map with given dimensions
    explicit Map(int width, int height);
    
    // Deleted copy constructor and assignment operator
    Map(const Map&) = delete;
    Map& operator=(const Map&) = delete;
    
    // Get the width of the map
    int getWidth() const;
    
    // Get the height of the map
    int getHeight() const;
    
    // Check if a given position is within the map boundaries
    bool isValidPosition(std::pair<int, int> position) const;
    
    // Draw the map (placeholder for drawing logic)
    void draw() const;

private:
    // Width of the map
    int width_;
    
    // Height of the map
    int height_;
};

#endif // MAP_H