#ifndef PADDLE_H
#define PADDLE_H

class Paddle {
private:
    float x_;
    float y_;
    float width_;
    float height_;
    float speed_;

public:
    Paddle();
    ~Paddle() = default;
    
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
    void set_size(float width, float height);
};

#endif // PADDLE_H