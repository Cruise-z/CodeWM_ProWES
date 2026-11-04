#ifndef BRICK_H
#define BRICK_H

class Brick {
private:
    int x_;
    int y_;
    int width_;
    int height_;
    bool destroyed_;

public:
    Brick(int x, int y, int width, int height);
    ~Brick() = default;
    
    void destroy();
    bool is_destroyed() const;
    int get_x() const;
    int get_y() const;
    int get_width() const;
    int get_height() const;
};

#endif // BRICK_H