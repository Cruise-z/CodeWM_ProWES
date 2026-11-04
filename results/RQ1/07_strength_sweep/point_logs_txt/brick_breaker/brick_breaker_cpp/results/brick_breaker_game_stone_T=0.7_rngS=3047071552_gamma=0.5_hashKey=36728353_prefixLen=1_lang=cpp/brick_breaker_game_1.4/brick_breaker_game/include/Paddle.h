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
    Paddle(float x = 0.0f, float y = 0.0f, float width = 100.0f, float height = 20.0f, float speed = 5.0f);
    
    void moveLeft();
    void moveRight();
    void updatePosition(float newX, float newY);
    
    float getX() const;
    float getY() const;
    float getWidth() const;
    float getHeight() const;
    float getSpeed() const;
};

#endif // PADDLE_H