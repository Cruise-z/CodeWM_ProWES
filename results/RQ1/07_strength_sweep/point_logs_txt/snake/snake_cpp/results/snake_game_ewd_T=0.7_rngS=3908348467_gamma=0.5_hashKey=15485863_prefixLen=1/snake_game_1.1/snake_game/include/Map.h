#ifndef MAP_H
#define MAP_H

#include "Snake.h"
#include <vector>

class Map {
public:
    static constexpr int kWidth = 20;
    static constexpr int kHeight = 20;
    
    Map();
    ~Map() = default;

    bool IsValidPosition(const Position& position) const;
    void Draw() const;

private:
    std::vector<std::vector<char>> grid_;
};

#endif // MAP_H