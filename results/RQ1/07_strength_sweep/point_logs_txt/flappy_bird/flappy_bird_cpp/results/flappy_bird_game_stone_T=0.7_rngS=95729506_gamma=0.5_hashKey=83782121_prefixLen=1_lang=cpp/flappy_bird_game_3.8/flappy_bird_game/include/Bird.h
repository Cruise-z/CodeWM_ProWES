#ifndef BIRD_H
#define BIRD_H

class Bird {
private:
    double position_y;
    double velocity;

public:
    Bird();
    ~Bird() = default;
    
    void flap();
    void fall();
    double getPosition() const;
    double getVelocity() const;
};

#endif // BIRD_H