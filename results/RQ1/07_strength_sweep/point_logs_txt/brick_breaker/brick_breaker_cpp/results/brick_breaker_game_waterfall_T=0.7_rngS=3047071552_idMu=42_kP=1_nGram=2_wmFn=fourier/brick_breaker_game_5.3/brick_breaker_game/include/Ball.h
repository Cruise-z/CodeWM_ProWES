#ifndef BALL_H
#define BALL_H

#include <cstdint>

class Ball {
private:
    float x_;
    float y_;
    float dx_;
    float dy_;
    float speed_;
    static constexpr float kDefaultSpeed = 2.0f;
    static constexpr float kDefaultRadius = 5.0f;
    float radius_;

public:
    explicit Ball(float x = 0.0f, float y = 0.0f);
    
    void move();
    void reset();
    
    // Getters
    float get_x() const;
    float get_y() const;
    float get_radius() const;
    
    // Setters
    void set_position(float x, float y);
    void set_velocity(float dx, float dy);
    void set_speed(float speed);
};

#endif // BALL_H