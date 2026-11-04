#ifndef BIRD_H
#define BIRD_H

class Bird {
private:
    float position_;

public:
    Bird();
    void flap();
    void fall();
    float get_position() const;
};

#endif // BIRD_H