#ifndef BIRD_H
#define BIRD_H

class Bird {
public:
    Bird();
    ~Bird();
    
    void flap();
    void fall();
    
    // Getters for position (assuming simple 2D coordinates)
    double getX() const;
    double getY() const;
    
    // Setters for position
    void setX(double x);
    void setY(double y);
    
    // Reset bird position to initial state
    void reset();

private:
    double x_;
    double y_;
    double velocity_;
    static constexpr double GRAVITY = 0.5;
    static constexpr double FLAP_FORCE = -8.0;
};

#endif // BIRD_H