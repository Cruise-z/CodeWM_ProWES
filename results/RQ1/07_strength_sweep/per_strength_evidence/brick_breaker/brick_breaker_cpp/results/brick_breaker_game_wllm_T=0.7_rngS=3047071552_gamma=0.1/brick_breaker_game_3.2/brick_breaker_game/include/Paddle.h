#ifndef PADDLE_H
#define PADDLE_H

class Paddle {
private:
    float x_;
    float y_;
    float width_;
    float height_;
    float velocity_;

public:
    Paddle(float x = 0.0f, float y = 0.0f, float width = 10.0f, float height = 50.0f);
    
    void moveUp();
    void moveDown();
    
    // Getters
    float getX() const;
    float getY() const;
    float getWidth() const;
    float getHeight() const;
    float getVelocity() const;
    
    // Setters
    void setX(float x);
    void setY(float y);
    void setVelocity(float v);
};

#endif // PADDLE_H