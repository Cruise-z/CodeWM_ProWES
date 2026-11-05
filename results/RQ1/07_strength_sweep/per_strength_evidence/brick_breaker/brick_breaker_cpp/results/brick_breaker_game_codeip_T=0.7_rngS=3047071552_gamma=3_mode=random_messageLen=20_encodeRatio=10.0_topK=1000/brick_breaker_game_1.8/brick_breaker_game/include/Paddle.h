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
    Paddle(int x = 0, int y = 0, int width = 100, int height = 20, int speed = 10);
    
    void moveLeft();
    void moveRight();
    
    int getX() const;
    int getY() const;
    int getWidth() const;
    int getHeight() const;
    int getSpeed() const;
    
    void setX(int x);
    void setY(int y);
    void setWidth(int width);
    void setHeight(int height);
    void setSpeed(int speed);
};

#endif // PADDLE_H