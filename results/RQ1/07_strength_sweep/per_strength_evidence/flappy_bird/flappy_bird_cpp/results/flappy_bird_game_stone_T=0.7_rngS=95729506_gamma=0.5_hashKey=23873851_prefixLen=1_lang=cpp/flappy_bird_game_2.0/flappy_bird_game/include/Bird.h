#ifndef BIRD_H
#define BIRD_H

class Bird {
private:
    double position_;
    double velocity_;

public:
    Bird();
    void flap();
    void fall();
    double GetPosition() const;
    double GetVelocity() const;
};

#endif // BIRD_H