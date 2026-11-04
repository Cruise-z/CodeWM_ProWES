#ifndef PADDLE_H
#define PADDLE_H

class Paddle {
private:
    int x_;
    int y_;
    int width_;
    int height_;

public:
    Paddle(int x = 0, int y = 0, int width = 0, int height = 0);
    
    void move(int delta_x);
    void setPosition(int x, int y);
    
    int getX() const;
    int getY() const;
    int getWidth() const;
    int getHeight() const;
};

#endif // PADDLE_H