#ifndef PADDLE_H
#define PADDLE_H

class Paddle {
private:
    double x_;
    double y_;
    double width_;
    double height_;
    double velocity_x_;

public:
    Paddle();
    ~Paddle() = default;
    
    // Movement
    void move();
    
    // Getters
    double getX() const;
    double getY() const;
    double getWidth() const;
    double getHeight() const;
    double getVelocityX() const;
    
    // Setters
    void setPosition(double x, double y);
    void setVelocity(double vx);
    
    // Reset paddle to center
    void reset();
};

#endif // PADDLE_H