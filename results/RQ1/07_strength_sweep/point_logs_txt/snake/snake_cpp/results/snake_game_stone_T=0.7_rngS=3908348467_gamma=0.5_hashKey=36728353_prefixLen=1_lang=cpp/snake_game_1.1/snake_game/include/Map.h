#ifndef MAP_H
#define MAP_H

#include <utility>

class Map {
public:
    Map(int width = 20, int height = 20);
    ~Map() = default;
    
    // Deleted copy constructor and assignment operator
    Map(const Map&) = delete;
    Map& operator=(const Map&) = delete;
    
    int getWidth() const;
    int getHeight() const;
    bool isInside(const std::pair<int, int>& pos) const;
    void draw() const;

private:
    int width_;
    int height_;
};

#endif // MAP_H