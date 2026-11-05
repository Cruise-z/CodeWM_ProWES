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
    Brick(int x = 0, int y = 0, int width = 20, int height = 10);
    
    void destroy();
    bool is_destroyed() const;
    int get_x() const;
    int get_y() const;
    int get_width() const;
    int get_height() const;
    void set_x(int x);
    void set_y(int y);
};

#endif // BRICK_H