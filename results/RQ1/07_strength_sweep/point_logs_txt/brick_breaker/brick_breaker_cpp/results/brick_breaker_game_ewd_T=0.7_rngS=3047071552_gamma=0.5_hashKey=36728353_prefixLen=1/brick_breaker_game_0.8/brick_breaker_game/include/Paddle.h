#ifndef PADDLE_H
#define PADDLE_H

class Paddle {
private:
    int x_;
    int y_;
    int width_;
    int height_;

public:
    Paddle(int x = 0, int y = 0, int width = 100, int height = 20);
    
    void moveLeft();
    void moveRight();
    
    int getX() const;
    int getY() const;
    int getWidth() const;
    int getHeight() const;
    
    void setX(int x);
    void setY(int y);
};

#endif // PADDLE_H