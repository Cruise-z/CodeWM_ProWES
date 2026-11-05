#ifndef BALL_H
#define BALL_H

class Ball {
private:
    float x_;
    float y_;
    float dx_;
    float dy_;

public:
    Ball();
    ~Ball() = default;
    
    void move();
    void setPosition(float x, float y);
    void setVelocity(float dx, float dy);
    std::pair<float, float> getPosition() const;
    std::pair<float, float> getVelocity() const;
};

#endif // BALL_H