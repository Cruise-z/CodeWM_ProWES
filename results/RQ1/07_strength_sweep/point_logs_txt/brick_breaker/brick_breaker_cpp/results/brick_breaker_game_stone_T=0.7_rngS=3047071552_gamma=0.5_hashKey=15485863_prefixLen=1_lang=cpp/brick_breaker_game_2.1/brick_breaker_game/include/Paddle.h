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
    explicit Paddle(float x = 0.0f, float y = 0.0f, float width = 10.0f, float height = 50.0f, float speed = 5.0f);

    // Move the paddle up
    void moveUp();

    // Move the paddle down
    void moveDown();

    // Getters
    float getX() const;
    float getY() const;
    float getWidth() const;
    float getHeight() const;

    // Setters
    void setX(float x);
    void setY(float y);
    void setWidth(float width);
    void setHeight(float height);
    void setSpeed(float speed);
};

#endif // PADDLE_H