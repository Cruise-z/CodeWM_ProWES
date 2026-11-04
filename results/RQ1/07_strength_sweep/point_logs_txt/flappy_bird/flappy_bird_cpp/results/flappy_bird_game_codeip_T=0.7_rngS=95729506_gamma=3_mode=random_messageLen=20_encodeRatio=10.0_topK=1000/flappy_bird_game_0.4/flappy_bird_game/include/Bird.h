#ifndef BIRD_H
#define BIRD_H

class Bird {
private:
    float position_y_;
    float velocity_;

public:
    Bird();
    void flap();
    void fall();
    float getPosition() const;
};

#endif // BIRD_H