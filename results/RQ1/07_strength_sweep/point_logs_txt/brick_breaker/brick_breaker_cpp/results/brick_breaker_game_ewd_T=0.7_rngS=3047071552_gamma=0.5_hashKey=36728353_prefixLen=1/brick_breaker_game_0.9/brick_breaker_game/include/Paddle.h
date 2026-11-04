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
    Paddle();
    ~Paddle() = default;
    
    void move(int direction);
    void setPosition(int x, int y);
    
    int getPositionX() const;
    int getPositionY() const;
    int getWidth() const;
    int getHeight() const;
};

#endif // PADDLE_H