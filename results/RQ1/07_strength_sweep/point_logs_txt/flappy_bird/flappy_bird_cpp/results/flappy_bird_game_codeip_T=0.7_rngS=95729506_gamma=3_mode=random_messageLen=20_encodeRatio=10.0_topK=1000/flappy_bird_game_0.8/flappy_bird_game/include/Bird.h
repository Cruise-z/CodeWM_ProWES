#ifndef BIRD_H
#define BIRD_H

class Bird {
private:
    double height;
    double velocity;

public:
    Bird();
    void flap();
    void fall();
    double getHeight() const;
    double getVelocity() const;
};

#endif // BIRD_H