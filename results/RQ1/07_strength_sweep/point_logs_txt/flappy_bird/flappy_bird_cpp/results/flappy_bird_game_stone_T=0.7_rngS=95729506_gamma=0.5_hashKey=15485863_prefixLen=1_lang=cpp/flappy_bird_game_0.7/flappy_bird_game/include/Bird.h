#ifndef BIRD_H
#define BIRD_H

class Bird {
public:
    Bird();
    ~Bird();
    
    void flap();
    void fall();
    
    // Get current y position (for testing purposes)
    double getYPosition() const;
    
    // Get current velocity (for testing purposes)
    double getVelocity() const;

private:
    double y_position_;
    double velocity_;
    static constexpr double GRAVITY_ = 0.5;
    static constexpr double FLAP_STRENGTH_ = -8.0;
};

#endif // BIRD_H