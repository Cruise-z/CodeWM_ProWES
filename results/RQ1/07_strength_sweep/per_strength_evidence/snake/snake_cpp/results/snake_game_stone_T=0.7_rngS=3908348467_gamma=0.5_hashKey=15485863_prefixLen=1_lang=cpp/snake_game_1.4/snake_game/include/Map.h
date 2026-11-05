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
    explicit Map();
    ~Map() = default;

    // Delete copy constructor and assignment operator to prevent copying
    Map(const Map&) = delete;
    Map& operator=(const Map&) = delete;

    Bounds GetBounds() const;
    bool IsInsideBounds(Position position) const;

private:
    Bounds bounds_;
};

#endif // MAP_H