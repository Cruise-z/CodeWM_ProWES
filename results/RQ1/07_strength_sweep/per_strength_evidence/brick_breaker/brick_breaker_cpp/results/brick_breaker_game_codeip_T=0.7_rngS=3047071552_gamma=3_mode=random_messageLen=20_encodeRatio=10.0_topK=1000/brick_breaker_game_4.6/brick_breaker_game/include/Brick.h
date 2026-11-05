#ifndef BRICK_H
#define BRICK_H

class Brick {
private:
    double x_;
    double y_;
    double width_;
    double height_;
    bool destroyed_;

public:
    Brick();
    ~Brick() = default;
    
    // State management
    void destroy();
    bool isDestroyed() const;
    
    // Getters
    double getX() const;
    double getY() const;
    double getWidth() const;
    double getHeight() const;
    
    // Setters
    void setPosition(double x, double y);
    
    // Reset brick to initial state
    void reset();
};

#endif // BRICK_H