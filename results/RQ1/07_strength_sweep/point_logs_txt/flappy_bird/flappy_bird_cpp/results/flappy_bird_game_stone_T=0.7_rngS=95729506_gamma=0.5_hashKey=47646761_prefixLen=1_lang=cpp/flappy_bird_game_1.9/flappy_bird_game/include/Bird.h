#ifndef BIRD_H
#define BIRD_H

class Bird {
private:
    int position_;

public:
    Bird();
    void flap();
    void fall();
    int get_position() const;
};

#endif // BIRD_H