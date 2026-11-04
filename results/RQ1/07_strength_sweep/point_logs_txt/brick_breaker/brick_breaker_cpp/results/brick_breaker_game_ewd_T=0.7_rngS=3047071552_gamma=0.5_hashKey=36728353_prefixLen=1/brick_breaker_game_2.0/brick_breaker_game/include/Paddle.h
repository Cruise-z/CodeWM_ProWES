#ifndef PADDLE_H
#define PADDLE_H

class Paddle {
private:
    float x_;
    float y_;
    float width_;
    float height_;
    float speed_;

public:
    // Constructor with default values
    explicit Paddle(float x = 350.0f, float y = 550.0f, float width = 100.0f, float height = 20.0f, float speed = 8.0f);
    
    // Move the paddle left or right
    void moveLeft();
    void moveRight();
    
    // Getters for paddle properties
    float getX() const;
    float getY() const;
    float getWidth() const;
    float getHeight() const;
    float getSpeed() const;
    
    // Setters for paddle properties
    void setX(float x);
    void setY(float y);
    void setWidth(float width);
    void setHeight(float height);
    void setSpeed(float speed);
};

#endif // PADDLE_H