#ifndef PADDLE_H
#define PADDLE_H

class Paddle {
private:
    int x_;
    int y_;
    int width_;
    int height_;

public:
    // Constructor with default values
    explicit Paddle(int x = 0, int y = 0, int width = 100, int height = 20);
    
    // Getters
    int getX() const;
    int getY() const;
    int getWidth() const;
    int getHeight() const;
    
    // Setters
    void setX(int x);
    void setY(int y);
    void setPosition(int x, int y);
    
    // Movement logic
    void moveLeft();
    void moveRight(int screenWidth);
};

#endif // PADDLE_H