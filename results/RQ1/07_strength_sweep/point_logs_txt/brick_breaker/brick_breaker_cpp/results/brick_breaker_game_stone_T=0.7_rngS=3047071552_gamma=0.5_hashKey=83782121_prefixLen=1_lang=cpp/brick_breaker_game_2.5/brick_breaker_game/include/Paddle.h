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
    
    void moveUp();
    void moveDown();
    int getX() const;
    int getY() const;
    int getWidth() const;
    int getHeight() const;
    int getSpeed() const;
};

#endif // PADDLE_H