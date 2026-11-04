#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

class Collision {
public:
    // Detect collision between ball and paddle
    static bool detect_ball_paddle(const Ball& ball, const Paddle& paddle);
    
    // Detect collision between ball and brick
    static bool detect_ball_brick(const Ball& ball, const Brick& brick);
    
    // Detect collision between ball and walls (left, right, top, bottom)
    static bool detect_wall_collision(const Ball& ball, double left, double right, double top, double bottom);
};

#endif // COLLISION_H