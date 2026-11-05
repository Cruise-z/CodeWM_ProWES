#ifndef PADDLE_H
#define PADDLE_H

class Paddle {
private:
    int x_;
    int y_;
    int width_;
    int height_;

public:
    Paddle(int x, int y, int width, int height);
    
    void moveLeft();
    void moveRight();
    void setPosition(int x, int y);
    int getX() const;
    int getY() const;
    int getWidth() const;
    int getHeight() const;
};

#endif // PADDLE_H