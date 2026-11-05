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
    Paddle(float x = 0.0f, float y = 0.0f, float width = 60.0f, float height = 10.0f, float velocity = 5.0f);
    
    void move_left();
    void move_right();
    void update_position();
    
    // Getters
    float get_x() const;
    float get_y() const;
    float get_width() const;
    float get_height() const;
    float get_velocity() const;
    
    // Setters
    void set_x(float x);
    void set_y(float y);
    void set_width(float width);
    void set_height(float height);
    void set_velocity(float velocity);
};

#endif // PADDLE_H