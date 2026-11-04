#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

class Collision {
public:
    Collision() = default;
    ~Collision() = default;
    
    bool detect_ball_paddle(const Ball& ball, const Paddle& paddle) const;
    bool detect_ball_brick(const Ball& ball, const Brick& brick) const;
    bool detect_wall_collision(const Ball& ball) const;
};

#endif // COLLISION_H