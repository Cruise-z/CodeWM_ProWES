#ifndef BIRD_H
#define BIRD_H

class Bird {
private:
    float x_;
    float y_;
    float velocity_;

public:
    Bird();
    void flap();
    void fall();
    float getX() const;
    float getY() const;
    float getVelocity() const;
};

#endif // BIRD_H