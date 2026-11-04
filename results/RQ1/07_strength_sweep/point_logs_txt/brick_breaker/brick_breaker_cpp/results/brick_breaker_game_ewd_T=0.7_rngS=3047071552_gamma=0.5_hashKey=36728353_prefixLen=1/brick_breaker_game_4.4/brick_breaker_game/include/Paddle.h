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
    Paddle(float x = 0.0f, float y = 0.0f, float width = 10.0f, float height = 50.0f, float speed = 5.0f);
    
    void moveUp();
    void moveDown();
    void reset();
    
    // Getters
    float getX() const;
    float getY() const;
    float getWidth() const;
    float getHeight() const;
    float getSpeed() const;
    
    // Setters
    void setX(float x);
    void setY(float y);
    void setWidth(float width);
    void setHeight(float height);
    void setSpeed(float speed);
};

#endif // PADDLE_H