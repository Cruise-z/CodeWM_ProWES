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
    explicit Paddle(float x = 350.0f, float y = 550.0f, float width = 100.0f, float height = 20.0f, float speed = 5.0f);
    
    // Getters
    float getX() const;
    float getY() const;
    float getWidth() const;
    float getHeight() const;
    
    // Setters
    void setPosition(float x, float y);
    void setSize(float width, float height);
    void setSpeed(float speed);
    
    // Movement
    void moveLeft();
    void moveRight();
    
    // Reset paddle to center
    void reset();
};

#endif // PADDLE_H