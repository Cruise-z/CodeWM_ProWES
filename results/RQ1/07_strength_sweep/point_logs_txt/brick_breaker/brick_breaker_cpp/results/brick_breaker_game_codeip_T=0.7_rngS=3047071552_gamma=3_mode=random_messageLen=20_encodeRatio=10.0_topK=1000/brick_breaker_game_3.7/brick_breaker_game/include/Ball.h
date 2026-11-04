#ifndef BALL_H
#define BALL_H

class Ball {
private:
    double x_;
    double y_;
    double dx_;
    double dy_;
    double radius_;

public:
    Ball(double x = 0.0, double y = 0.0, double dx = 0.0, double dy = 0.0, double radius = 5.0);
    
    void move();
    void setPosition(double x, double y);
    void setVelocity(double dx, double dy);
    void setRadius(double radius);
    
    double getX() const;
    double getY() const;
    double getDX() const;
    double getDY() const;
    double getRadius() const;
};

#endif // BALL_H