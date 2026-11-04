#ifndef BIRD_H
#define BIRD_H

class Bird {
public:
    Bird();
    void flap();
    void fall();
    double getPosition() const;
    double getVelocity() const;

private:
    double position_;
    double velocity_;
    static constexpr double kGravity_ = 0.5;
    static constexpr double kFlapForce_ = -8.0;
};

#endif // BIRD_H