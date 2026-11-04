#ifndef BALL_H
#define BALL_H

class Ball {
private:
    float x_;
    float y_;
    float dx_;
    float dy_;
    float speed_;

public:
    Ball();
    ~Ball() = default;
    
    void move();
    void reset();
    
    // Getters
    float get_x() const;
    float get_y() const;
    float get_radius() const;
    
    // Setters
    void set_position(float x, float y);
    void set_velocity(float dx, float dy);
};

#endif // BALL_H