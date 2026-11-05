#ifndef MAP_H
#define MAP_H

// Forward declaration to avoid circular dependencies
struct Position;

class Map {
public:
    // Constructor that initializes the map with given width and height
    explicit Map(int width = 10, int height = 10);
    ~Map() = default;
    
    // Check if a given position is valid (within map boundaries)
    bool isValidPosition(int x, int y) const;
    
    // Get the width of the map
    int getWidth() const;
    
    // Get the height of the map
    int getHeight() const;
    
    // Draw the map (for visualization purposes)
    void draw() const;

private:
    int width_;   // Width of the map
    int height_;  // Height of the map
};

#endif // MAP_H