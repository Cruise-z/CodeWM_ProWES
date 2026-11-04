#ifndef BRICK_H
#define BRICK_H

class Brick {
public:
    Brick();
    ~Brick();
    
    void destroy();
    bool isDestroyed() const;
    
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
    bool destroyed_;
    static constexpr float kDefaultWidth_ = 80.0f;
    static constexpr float kDefaultHeight_ = 30.0f;
    static constexpr float kDefaultX_ = 100.0f;
    static constexpr float kDefaultY_ = 100.0f;
};

#endif // BRICK_H