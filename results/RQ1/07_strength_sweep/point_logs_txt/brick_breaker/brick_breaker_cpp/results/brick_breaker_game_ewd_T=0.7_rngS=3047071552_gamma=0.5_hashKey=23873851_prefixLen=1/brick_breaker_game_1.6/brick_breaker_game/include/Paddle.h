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
    explicit Paddle(float x = 0.0f, float y = 0.0f, float width = 80.0f, float height = 10.0f, float speed = 5.0f);
    
    // Destructor
    ~Paddle() = default;
    
    // Getters
    float getX() const;
    float getY() const;
    float getWidth() const;
    float getHeight() const;
    float getSpeed() const;
    
    // Setters
    void setPosition(float x, float y);
    void setSize(float width, float height);
    void setSpeed(float speed);
    
    // Movement logic
    void moveLeft();
    void moveRight();
};

#endif // PADDLE_H