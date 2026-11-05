#ifndef PADDLE_H
#define PADDLE_H

class Paddle {
private:
    int x_;
    int y_;
    int width_;
    int height_;

public:
    Paddle(int x = 0, int y = 0, int width = 20, int height = 5);
    
    void move_left();
    void move_right();
    int get_x() const;
    int get_y() const;
    int get_width() const;
    int get_height() const;
    void set_x(int x);
    void set_y(int y);
};

#endif // PADDLE_H