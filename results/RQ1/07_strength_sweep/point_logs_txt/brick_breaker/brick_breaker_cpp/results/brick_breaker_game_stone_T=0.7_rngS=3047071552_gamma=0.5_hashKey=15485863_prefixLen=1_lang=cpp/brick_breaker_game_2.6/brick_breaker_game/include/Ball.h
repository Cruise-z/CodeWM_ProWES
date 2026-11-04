#ifndef BALL_H
#define BALL_H

class Ball {
private:
    double x_;
    double y_;
    double velocity_x_;
    double velocity_y_;
    double radius_;

public:
    // Constructor with default values
    explicit Ball(double x = 0.0, double y = 0.0, double velocity_x = 0.0, 
                  double velocity_y = 0.0, double radius = 10.0);

    // Getters
    double getX() const;
    double getY() const;
    double getVelocityX() const;
    double getVelocityY() const;
    double getRadius() const;

    // Setters
    void setX(double x);
    void setY(double y);
    void setVelocityX(double velocity_x);
    void setVelocityY(double velocity_y);
    void setRadius(double radius);

    // Move the ball based on its velocity
    void move();

    // Reverse the horizontal velocity
    void reverseXVelocity();

    // Reverse the vertical velocity
    void reverseYVelocity();

    // Reset the ball to center with given velocity
    void reset(double velocity_x = 2.0, double velocity_y = 2.0);
};

#endif // BALL_H