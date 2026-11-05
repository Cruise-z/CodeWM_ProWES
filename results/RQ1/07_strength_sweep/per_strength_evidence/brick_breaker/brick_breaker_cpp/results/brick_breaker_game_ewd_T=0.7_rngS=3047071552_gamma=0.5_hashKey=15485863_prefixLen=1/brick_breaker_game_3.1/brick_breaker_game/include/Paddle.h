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
    // Constructor with default values
    explicit Paddle(int x = 0, int y = 0, int width = 100, int height = 20, int speed = 5);
    
    // Getters
    int getX() const;
    int getY() const;
    int getWidth() const;
    int getHeight() const;
    int getSpeed() const;
    
    // Setters
    void setPosition(int x, int y);
    void setSize(int width, int height);
    void setSpeed(int speed);
    
    // Movement logic
    void moveLeft();
    void moveRight(int windowWidth);
};

#endif // PADDLE_H