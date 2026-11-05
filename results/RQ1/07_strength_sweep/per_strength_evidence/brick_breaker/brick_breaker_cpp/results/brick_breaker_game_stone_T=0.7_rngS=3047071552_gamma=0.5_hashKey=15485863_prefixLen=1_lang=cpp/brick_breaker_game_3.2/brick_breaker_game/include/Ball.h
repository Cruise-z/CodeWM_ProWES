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
    // Constructor with default values
    explicit Ball(float x = 0.0f, float y = 0.0f, float radius = 5.0f);
    
    // Destructor
    ~Ball() = default;
    
    // Move the ball based on its velocity
    void move();
    
    // Getters
    float get_x() const;
    float get_y() const;
    float get_radius() const;
    
    // Setters
    void set_position(float x, float y);
    void set_velocity(float vx, float vy);
    
    // Reset ball to initial position
    void reset();
};

#endif // BALL_H