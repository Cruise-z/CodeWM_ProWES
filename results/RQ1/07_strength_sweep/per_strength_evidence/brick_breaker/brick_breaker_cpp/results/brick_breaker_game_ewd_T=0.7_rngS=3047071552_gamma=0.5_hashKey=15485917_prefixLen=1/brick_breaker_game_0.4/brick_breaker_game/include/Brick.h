#ifndef BRICK_H
#define BRICK_H

class Brick {
private:
    double x_;
    double y_;
    double width_;
    double height_;
    bool destroyed_;

public:
    Brick(double x = 0.0, double y = 0.0, double width = 50.0, double height = 20.0);
    
    void destroy();
    bool is_destroyed() const;
    
    // Getters
    double get_x() const;
    double get_y() const;
    double get_width() const;
    double get_height() const;
    
    // Setters
    void set_x(double x);
    void set_y(double y);
};

#endif // BRICK_H