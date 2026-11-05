#ifndef BRICK_H
#define BRICK_H

class Brick {
private:
    float x_;
    float y_;
    float width_;
    float height_;
    bool is_destroyed_;

public:
    Brick();
    ~Brick() = default;
    
    void destroy();
    void reset();
    
    // Getters
    float get_x() const;
    float get_y() const;
    float get_width() const;
    float get_height() const;
    bool is_destroyed() const;
    
    // Setters
    void set_position(float x, float y);
    void set_size(float width, float height);
};

#endif // BRICK_H