#ifndef PADDLE_H
#define PADDLE_H

class Paddle {
private:
    int x_;
    int y_;
    int width_;
    int height_;
    int speed_;

public:
    Paddle(int x, int y, int width, int height, int speed = 5);
    ~Paddle() = default;
    
    void move_left();
    void move_right();
    int get_x() const;
    int get_y() const;
    int get_width() const;
    int get_height() const;
};

#endif // PADDLE_H