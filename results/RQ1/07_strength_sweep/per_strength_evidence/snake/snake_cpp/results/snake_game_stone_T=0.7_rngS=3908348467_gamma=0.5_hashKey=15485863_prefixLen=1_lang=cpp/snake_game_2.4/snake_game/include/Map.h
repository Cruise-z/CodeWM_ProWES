#ifndef MAP_H
#define MAP_H

#include <vector>

// Forward declaration to avoid circular dependency
struct Position;

class Map {
public:
    // Default map dimensions
    static constexpr int kWidth = 20;
    static constexpr int kHeight = 20;
    
    Map();
    ~Map() = default;
    
    // Draw the map (can be extended for visual rendering)
    void Draw() const;
    
    // Check if position is within map boundaries
    bool IsValidPosition(const Position& pos) const;
    
    // Get map dimensions
    int GetWidth() const;
    int GetHeight() const;

private:
    int width_;
    int height_;
};

#endif // MAP_H