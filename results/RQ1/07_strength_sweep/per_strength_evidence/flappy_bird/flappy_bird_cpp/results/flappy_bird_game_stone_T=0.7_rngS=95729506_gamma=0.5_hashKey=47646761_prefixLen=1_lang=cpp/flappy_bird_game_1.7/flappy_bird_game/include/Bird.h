#ifndef BIRD_H
#define BIRD_H

class Bird {
private:
    double position;
    double velocity;
    static constexpr double GRAVITY = 0.5;
    static constexpr double FLAP_STRENGTH = -8.0;

public:
    Bird();
    void flap();
    void fall();
    double getPosition() const;
    double getVelocity() const;
};

#endif // BIRD_H