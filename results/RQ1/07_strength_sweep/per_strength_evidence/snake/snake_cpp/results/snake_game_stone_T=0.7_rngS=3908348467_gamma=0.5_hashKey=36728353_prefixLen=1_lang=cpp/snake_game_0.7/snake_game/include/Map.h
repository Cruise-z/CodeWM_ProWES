#ifndef MAP_H
#define MAP_H

class Map {
public:
    Map(int width, int height);
    ~Map() = default;
    
    int GetWidth() const;
    int GetHeight() const;
    bool IsWithinBounds(int x, int y) const;
    void Draw() const;

private:
    int width_;
    int height_;
};

#endif // MAP_H