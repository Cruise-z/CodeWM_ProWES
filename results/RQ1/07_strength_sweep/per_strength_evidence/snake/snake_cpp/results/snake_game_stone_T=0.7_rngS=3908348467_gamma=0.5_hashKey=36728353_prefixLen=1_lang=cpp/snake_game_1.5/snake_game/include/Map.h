#ifndef MAP_H
#define MAP_H

#include <vector>

struct Position {
    int x;
    int y;
    
    bool operator==(const Position& other) const {
        return x == other.x && y == other.y;
    }
};

class Map {
public:
    Map(int width = 20, int height = 20);
    ~Map();
    
    int getWidth() const;
    int getHeight() const;
    bool isWithinBounds(const Position& pos) const;
    void draw() const;

private:
    int width_;
    int height_;
    std::vector<std::vector<char>> grid_;
};

#endif // MAP_H