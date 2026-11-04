#ifndef BIRD_H
#define BIRD_H

class Bird {
public:
    Bird();
    ~Bird() = default;
    
    void flap();
    void fall();
    
    // Getters for testing and game logic
    double getX() const;
    double getY() const;
    double getVelocity() const;

private:
    double x_;
    double y_;
    double velocity_;
    static constexpr double GRAVITY_ = 0.5;
    static constexpr double FLAP_STRENGTH_ = -8.0;
};

#endif // BIRD_H