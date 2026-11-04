#ifndef BIRD_H
#define BIRD_H

class Bird {
public:
    Bird();
    void flap();
    void fall();
    bool is_falling() const;
    float get_position() const;

private:
    bool falling_;
    float position_;
};

#endif // BIRD_H