#ifndef MAP_H
#define MAP_H

#include <vector>
#include <utility>

class Map {
public:
    // Constructor that initializes the map with given dimensions
    explicit Map(int width = 20, int height = 20);
    
    // Deleted copy constructor and assignment operator
    Map(const Map&) = delete;
    Map& operator=(const Map&) = delete;
    
    // Get the width of the map
    int getWidth() const;
    
    // Get the height of the map
    int getHeight() const;
    
    // Check if a point is within the bounds of the map
    bool isWithinBounds(const std::pair<int, int>& point) const;
    
    // Draw the map (placeholder for visualization)
    void draw() const;

private:
    // Width of the map
    int width_;
    
    // Height of the map
    int height_;
};

#endif // MAP_H