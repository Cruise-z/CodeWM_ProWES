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
    
    void move(int direction);
    int getX() const;
    int getY() const;
    int getWidth() const;
    int getHeight() const;
};

#endif // PADDLE_H