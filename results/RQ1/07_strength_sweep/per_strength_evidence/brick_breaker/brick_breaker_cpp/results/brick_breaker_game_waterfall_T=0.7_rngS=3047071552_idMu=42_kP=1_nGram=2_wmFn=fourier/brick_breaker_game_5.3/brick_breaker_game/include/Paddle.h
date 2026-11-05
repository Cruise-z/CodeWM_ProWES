#ifndef PADDLE_H
#define PADDLE_H

#include <cstdint>

class Paddle {
private:
    float x_;
    float y_;
    float width_;
    float height_;
    float speed_;
    static constexpr float kDefaultWidth = 100.0f;
    static constexpr float kDefaultHeight = 15.0f;
    static constexpr float kDefaultSpeed = 5.0f;

public:
    explicit Paddle(float x = 0.0f, float y = 0.0f);
    
    void move_left();
    void move_right();
    void reset();
    
    // Getters
    float get_x() const;
    float get_y() const;
    float get_width() const;
    float get_height() const;
    
    // Setters
    void set_position(float x, float y);
    void set_speed(float speed);
};

#endif // PADDLE_H