#ifndef BALL_H
#define BALL_H

class Ball {
private:
    double x;
    double y;
    double dx;
    double dy;
    double radius;

public:
    Ball(double startX = 400.0, double startY = 300.0, double startDx = 2.0, double startDy = -2.0, double ballRadius = 10.0);
    
    void move();
    void setPosition(double newX, double newY);
    void setVelocity(double newDx, double newDy);
    double getX() const;
    double getY() const;
    double getDX() const;
    double getDY() const;
    double getRadius() const;
};

#endif // BALL_H