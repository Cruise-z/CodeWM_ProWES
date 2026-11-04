#ifndef MAP_H
#define MAP_H

#include <vector>
#include <iostream>

// Forward declaration to avoid circular dependency
struct Position;

class Map {
private:
    static constexpr int WIDTH = 20;
    static constexpr int HEIGHT = 20;
    std::vector<std::vector<char>> grid_;

public:
    Map();
    ~Map() = default;
    
    void Draw() const;
    bool IsInside(const Position& position) const;
    bool IsOccupied(const Position& position) const;
    int GetWidth() const;
    int GetHeight() const;
};

#endif // MAP_H