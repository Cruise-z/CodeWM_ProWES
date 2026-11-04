#ifndef PADDLE_H
#define PADDLE_H

class Paddle {
private:
    float x_;
    float y_;
    float width_;
    float height_;
    float velocity_x_;
    float max_speed_;

public:
    // Constructor with default values
    explicit Paddle(float x = 0.0f, float y = 0.0f, float width = 60.0f, float height = 10.0f);
    
    // Destructor
    ~Paddle() = default;
    
    // Move the paddle based on its velocity
    void move();
    
    // Getters
    float get_x() const;
    float get_y() const;
    float get_width() const;
    float get_height() const;
    
    // Setters
    void set_x(float x);
    void set_y(float y);
    void set_velocity_x(float vx);
    void set_max_speed(float speed);
    
    // Reset paddle position
    void reset(float x, float y);
    
    // Methods for controlling paddle movement
    void move_left();
    void move_right();
    void stop();
};

#endif // PADDLE_H