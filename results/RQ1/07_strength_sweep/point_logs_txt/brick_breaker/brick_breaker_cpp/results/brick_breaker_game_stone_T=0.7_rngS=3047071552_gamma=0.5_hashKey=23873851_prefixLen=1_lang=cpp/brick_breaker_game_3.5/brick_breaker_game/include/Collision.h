#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

class Collision {
public:
    Collision() = default;
    ~Collision() = default;
    
    static bool detect(const Ball& ball, const Paddle& paddle);
    static bool detect(const Ball& ball, const Brick& brick);
};

#endif // COLLISION_H