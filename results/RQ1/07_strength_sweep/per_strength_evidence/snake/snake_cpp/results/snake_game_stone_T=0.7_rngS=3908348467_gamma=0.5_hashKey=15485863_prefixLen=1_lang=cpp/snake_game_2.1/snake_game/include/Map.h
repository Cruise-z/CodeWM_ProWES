#ifndef MAP_H
#define MAP_H

#include <vector>
#include "Snake.h"
#include "Food.h"

class Map {
private:
    static const int WIDTH = 20;
    static const int HEIGHT = 20;
    std::vector<std::vector<char>> grid_;

public:
    Map();
    ~Map() = default;
    
    // Drawing methods
    void Draw(const Snake& snake, const Food& food) const;
    
    // Boundary methods
    bool IsWithinBounds(const Position& pos) const;
    bool IsCollisionWithWall(const Position& pos) const;
    
    // Utility methods
    int GetWidth() const;
    int GetHeight() const;
};

#endif // MAP_H