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
    // Constructor with default values
    explicit Brick(double x = 0.0, double y = 0.0, double width = 80.0, 
                   double height = 20.0, bool destroyed = false);
    
    // Getters
    double get_x() const;
    double get_y() const;
    double get_width() const;
    double get_height() const;
    bool is_destroyed() const;
    
    // Setters
    void set_x(double x);
    void set_y(double y);
    void set_width(double width);
    void set_height(double height);
    void set_destroyed(bool destroyed);
    
    // Brick destruction logic
    void destroy();
};

#endif // BRICK_H