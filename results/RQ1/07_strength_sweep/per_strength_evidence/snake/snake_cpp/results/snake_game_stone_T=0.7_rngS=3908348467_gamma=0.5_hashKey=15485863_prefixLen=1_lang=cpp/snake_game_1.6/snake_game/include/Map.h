#ifndef MAP_H
#define MAP_H

#include <utility>

struct Bounds {
    int width;
    int height;
};

struct Position {
    int x;
    int y;
};

class Map {
public:
    Map();
    ~Map() = default;

    Bounds GetBounds() const;
    bool IsWithinBounds(const Position& position) const;

private:
    Bounds bounds_;
};

#endif // MAP_H