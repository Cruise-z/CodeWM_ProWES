#ifndef MAP_H
#define MAP_H

#include <utility>

class Map {
public:
    // Constructor initializes map with given dimensions
    explicit Map(int width = 20, int height = 20);
    
    // Deleted copy constructor and assignment operator
    Map(const Map&) = delete;
    Map& operator=(const Map&) = delete;
    
    // Check if position is within map boundaries
    bool isValidPosition(std::pair<int, int> position) const;
    
    // Get map dimensions
    std::pair<int, int> getDimensions() const;
    
    // Draw the map (placeholder for drawing functionality)
    void draw() const;

private:
    // Map dimensions
    int width_;
    int height_;
};

#endif // MAP_H