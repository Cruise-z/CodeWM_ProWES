#ifndef MAP_H
#define MAP_H

#include <vector>

// Forward declaration to avoid circular dependency
struct Position;

class Map {
public:
    // Default map size
    static constexpr int kDefaultWidth = 20;
    static constexpr int kDefaultHeight = 20;
    
    // Constructor with default size
    explicit Map(int width = kDefaultWidth, int height = kDefaultHeight);
    ~Map() = default;

    // Get map dimensions
    int GetWidth() const;
    int GetHeight() const;
    
    // Check if position is within map bounds
    bool IsWithinBounds(const Position& position) const;
    
    // Draw the map (for visualization purposes)
    void Draw() const;

private:
    int width_;
    int height_;
};

#endif // MAP_H