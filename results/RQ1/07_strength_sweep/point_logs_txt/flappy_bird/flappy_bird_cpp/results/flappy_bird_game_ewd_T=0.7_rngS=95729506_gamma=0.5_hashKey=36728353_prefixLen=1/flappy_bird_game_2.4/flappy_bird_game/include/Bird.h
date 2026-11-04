#ifndef BIRD_H
#define BIRD_H

class Bird {
public:
    Bird();
    ~Bird();
    
    void flap();
    void fall();
    
private:
    bool is_flapping_;
    float position_y_;
    float velocity_y_;
};

#endif // BIRD_H