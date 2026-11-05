#ifndef BIRD_H
#define BIRD_H

class Bird {
public:
    Bird();
    void flap();
    void fall();
    bool isFlying() const;
    double getPosition() const;

private:
    bool flying_;
    double position_;
};

#endif // BIRD_H