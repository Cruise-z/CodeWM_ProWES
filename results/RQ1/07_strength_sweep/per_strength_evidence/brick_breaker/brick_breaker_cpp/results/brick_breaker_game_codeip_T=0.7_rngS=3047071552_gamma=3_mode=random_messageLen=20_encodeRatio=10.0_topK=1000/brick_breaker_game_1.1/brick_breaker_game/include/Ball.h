#ifndef BALL_H
#define BALL_H

#include <utility>

class Ball {
private:
    std::pair<int, int> position_;
    std::pair<int, int> velocity_;

public:
    Ball();
    ~Ball() = default;
    
    void move();
    void setPosition(int x, int y);
    void setVelocity(int dx, int dy);
    std::pair<int, int> getPosition() const;
    std::pair<int, int> getVelocity() const;
};

#endif // BALL_H