#ifndef BIRD_H
#define BIRD_H

class Bird {
private:
    double y_position;
    double velocity;

public:
    Bird();
    ~Bird() = default;
    
    void flap();
    void fall();
    double get_y_position() const;
};

#endif // BIRD_H