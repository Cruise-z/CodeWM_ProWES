#ifndef BRICK_H
#define BRICK_H

class Brick {
private:
    float x_;
    float y_;
    float width_;
    float height_;
    bool is_destroyed_;

public:
    Brick();
    ~Brick() = default;
    
    // Getters
    float getX() const;
    float getY() const;
    float getWidth() const;
    float getHeight() const;
    bool getIsDestroyed() const;
    
    // Setters
    void setPosition(float x, float y);
    void setSize(float width, float height);
    
    // Brick state management
    void destroy();
    bool isColliding(const Brick& other) const;
};

#endif // BRICK_H