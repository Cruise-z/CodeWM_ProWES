#ifndef BIRD_H
#define BIRD_H

class Bird {
private:
    float y_position_;
    float velocity_;

public:
    Bird();
    ~Bird() = default;
    
    void flap();
    void fall();
    float get_y_position() const;
};

#endif // BIRD_H