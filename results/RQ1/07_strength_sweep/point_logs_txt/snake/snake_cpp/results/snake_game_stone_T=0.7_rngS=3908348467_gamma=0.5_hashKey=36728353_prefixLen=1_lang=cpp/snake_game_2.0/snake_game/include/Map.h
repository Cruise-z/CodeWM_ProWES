#ifndef MAP_H
#define MAP_H

class Map {
public:
    // Constructor
    Map(int width, int height);
    
    // Destructor
    ~Map() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    Map(const Map&) = delete;
    Map& operator=(const Map&) = delete;
    
    // Getters
    int getWidth() const;
    int getHeight() const;
    
    // Check if position is within map boundaries
    bool isWithinBounds(const Position& pos) const;
    
    // Draw the map (placeholder for UI rendering)
    void draw() const;

private:
    int width_;
    int height_;
};

#endif // MAP_H