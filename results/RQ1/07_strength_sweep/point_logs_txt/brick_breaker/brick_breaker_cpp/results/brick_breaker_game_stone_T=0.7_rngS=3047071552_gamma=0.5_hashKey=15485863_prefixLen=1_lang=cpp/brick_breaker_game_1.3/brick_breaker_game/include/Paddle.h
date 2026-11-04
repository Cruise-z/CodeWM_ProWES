#ifndef PADDLE_H
#define PADDLE_H

class Paddle {
private:
    float x_;
    float y_;
    float width_;
    float height_;
    float velocity_;

public:
    Paddle(float x = 0.0f, float y = 0.0f, float width = 10.0f, float height = 50.0f);
    
    void move_up();
    void move_down();
    void update_position(float dt);
    
    // Getters
    float get_x() const;
    float get_y() const;
    float get_width() const;
    float get_height() const;
    float get_velocity() const;
    
    // Setters
    void set_x(float x);
    void set_y(float y);
    void set_velocity(float velocity);
    
    // Utility methods
    void reset(float x, float y);
};

#endif // PADDLE_H