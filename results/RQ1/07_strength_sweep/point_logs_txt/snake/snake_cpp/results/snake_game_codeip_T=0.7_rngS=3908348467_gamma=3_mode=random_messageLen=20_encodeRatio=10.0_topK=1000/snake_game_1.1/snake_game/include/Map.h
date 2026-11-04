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
    static constexpr int DEFAULT_WIDTH = 20;
    static constexpr int DEFAULT_HEIGHT = 20;
    
    explicit Map(int width = DEFAULT_WIDTH, int height = DEFAULT_HEIGHT);
    ~Map() = default;
    
    int get_width() const;
    int get_height() const;
    bool is_inside(const Position& position) const;
    void draw() const;

private:
    int width_;
    int height_;
};

#endif // MAP_H