#ifndef BIRD_H
#define BIRD_H

class Bird {
private:
    float position_;
    float velocity_;

public:
    Bird();
    void flap();
    void fall();
    float get_position() const;
    float get_velocity() const;
};

#endif // BIRD_H