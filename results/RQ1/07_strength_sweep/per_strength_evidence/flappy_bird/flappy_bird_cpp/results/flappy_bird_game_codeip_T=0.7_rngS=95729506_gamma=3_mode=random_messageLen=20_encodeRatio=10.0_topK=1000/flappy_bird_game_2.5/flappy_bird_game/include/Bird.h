#ifndef BIRD_H
#define BIRD_H

class Bird {
public:
    Bird();
    ~Bird() = default;
    
    void flap();
    void fall();
    
    double get_y_position() const;
    double get_velocity() const;

private:
    double y_position_;
    double velocity_;
    static constexpr double GRAVITY_ = 0.5;
    static constexpr double FLAP_STRENGTH_ = -8.0;
};

#endif // BIRD_H