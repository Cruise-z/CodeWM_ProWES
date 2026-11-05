#ifndef BALL_H
#define BALL_H

class Ball {
private:
    double x_;
    double y_;
    double velocity_x_;
    double velocity_y_;

public:
    Ball();
    ~Ball() = default;
    
    // Movement
    void move();
    
    // Getters
    double getX() const;
    double getY() const;
    double getVelocityX() const;
    double getVelocityY() const;
    
    // Setters
    void setPosition(double x, double y);
    void setVelocity(double vx, double vy);
    
    // Reset ball to center
    void reset();
};

#endif // BALL_H