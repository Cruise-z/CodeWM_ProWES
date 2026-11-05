#ifndef MAP_H
#define MAP_H

#include <vector>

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
    
    // Check if a position is within the bounds of the map
    bool isValidPosition(const Position& pos) const;
    
    // Check if a position is occupied by the snake (placeholder for future implementation)
    bool isOccupied(const Position& pos) const;
    
    // Draw the map (placeholder for future implementation)
    void draw() const;

private:
    int width_;
    int height_;
    std::vector<std::vector<bool>> grid_;  // Grid to represent map state (occupied or not)
};

#endif // MAP_H