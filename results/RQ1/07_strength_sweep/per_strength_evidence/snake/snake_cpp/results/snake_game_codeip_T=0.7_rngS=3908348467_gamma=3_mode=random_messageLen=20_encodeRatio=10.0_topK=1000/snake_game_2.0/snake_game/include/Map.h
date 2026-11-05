#ifndef MAP_H
#define MAP_H

class Map {
public:
    // Constructor initializes the map with given width and height
    explicit Map(int width, int height);
    
    // Get the width of the map
    int getWidth() const;
    
    // Get the height of the map
    int getHeight() const;
    
    // Check if a position is within the map boundaries
    bool isWithinBounds(const Position& position) const;
    
    // Draw the map (for visualization purposes)
    void draw() const;

private:
    // Width of the map
    int width_;
    
    // Height of the map
    int height_;
};

#endif // MAP_H