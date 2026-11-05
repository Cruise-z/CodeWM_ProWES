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
    void update_position();
    
    // Getters
    float get_x() const;
    float get_y() const;
    float get_radius() const;
    float get_velocity_x() const;
    float get_velocity_y() const;
    
    // Setters
    void set_x(float x);
    void set_y(float y);
    void set_velocity_x(float velocity_x);
    void set_velocity_y(float velocity_y);
    void set_radius(float radius);
    
    // Collision helpers
    bool is_colliding_with_paddle(float paddle_x, float paddle_y, float paddle_width, float paddle_height) const;
    bool is_colliding_with_brick(float brick_x, float brick_y, float brick_width, float brick_height) const;
};

#endif // BALL_H