#ifndef MAP_H
#define MAP_H

class Map {
public:
    explicit Map(int width, int height);
    ~Map() = default;
    
    int get_width() const;
    int get_height() const;
    bool is_within_bounds(const Position& pos) const;

private:
    int width_;
    int height_;
};

#endif // MAP_H