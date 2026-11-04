#ifndef MAP_H
#define MAP_H

class Map {
public:
    Map(int width = 20, int height = 20);
    ~Map() = default;
    
    int getWidth() const;
    int getHeight() const;
    bool isInside(const Position& pos) const;
    void draw() const;

private:
    int width_;
    int height_;
};

#endif // MAP_H