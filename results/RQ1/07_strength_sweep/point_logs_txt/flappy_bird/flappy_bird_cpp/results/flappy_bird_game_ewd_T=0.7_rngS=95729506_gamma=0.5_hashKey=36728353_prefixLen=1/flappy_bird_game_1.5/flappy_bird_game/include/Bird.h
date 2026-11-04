#ifndef BIRD_H
#define BIRD_H

class Bird {
public:
    Bird();
    ~Bird();
    
    void flap();
    void fall();
    
    // Getters for testing purposes
    double getPosition() const;
    double getVelocity() const;

private:
    double position_;
    double velocity_;
    static constexpr double kGravity_ = 0.5;
    static constexpr double kFlapStrength_ = -8.0;
};

#endif // BIRD_H