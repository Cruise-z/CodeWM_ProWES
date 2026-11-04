#ifndef MAP_H
#define MAP_H

#include <vector>

class Map {
public:
    // Constructor with default size (20x20)
    explicit Map(int width = 20, int height = 20);
    
    // Destructor
    ~Map() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    Map(const Map&) = delete;
    Map& operator=(const Map&) = delete;
    
    // Draw the map (for visualization purposes)
    void Draw() const;
    
    // Get the width of the map
    int GetWidth() const;
    
    // Get the height of the map
    int GetHeight() const;
    
    // Check if a position is within the map boundaries
    bool IsWithinBounds(int x, int y) const;
    
    // Check if a position is within the map boundaries (using Position struct)
    bool IsWithinBounds(const Position& pos) const;

private:
    int width_;   // Width of the map
    int height_;  // Height of the map
};

#endif // MAP_H