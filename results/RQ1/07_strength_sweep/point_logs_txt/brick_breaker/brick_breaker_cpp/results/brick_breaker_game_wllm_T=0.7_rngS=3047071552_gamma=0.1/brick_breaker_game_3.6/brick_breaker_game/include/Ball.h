#ifndef BALL_H
#define BALL_H

class Ball {
private:
    float x_;
    float y_;
    float velocity_x_;
    float velocity_y_;
    float radius_;

public:
    Ball(float x = 0.0f, float y = 0.0f, float radius = 5.0f);
    
    void move();
    void changeDirectionX();
    void changeDirectionY();
    
    float getX() const;
    float getY() const;
    float getRadius() const;
    void setX(float x);
    void setY(float y);
};

#endif // BALL_H