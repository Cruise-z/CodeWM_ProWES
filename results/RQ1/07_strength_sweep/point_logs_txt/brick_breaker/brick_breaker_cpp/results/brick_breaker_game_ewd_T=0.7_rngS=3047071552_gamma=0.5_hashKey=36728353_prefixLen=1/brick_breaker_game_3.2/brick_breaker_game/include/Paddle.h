#ifndef PADDLE_H
#define PADDLE_H

class Paddle {
public:
    Paddle();
    ~Paddle();
    
    void move();
    void moveLeft();
    void moveRight();
    
    // Getters for position
    float getX() const;
    float getY() const;
    
    // Setters for position
    void setX(float x);
    void setY(float y);
    
    // Getters for dimensions
    float getWidth() const;
    float getHeight() const;

private:
    float x_;
    float y_;
    float width_;
    float height_;
    static constexpr float kDefaultWidth_ = 100.0f;
    static constexpr float kDefaultHeight_ = 20.0f;
    static constexpr float kDefaultX_ = 350.0f;
    static constexpr float kDefaultY_ = 580.0f;
};

#endif // PADDLE_H