#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

class Collision {
public:
    // Check collision between ball and paddle
    static bool detect_ball_paddle(const Ball& ball, const Paddle& paddle);
    
    // Check collision between ball and brick
    static bool detect_ball_brick(const Ball& ball, const Brick& brick);
    
    // Check collision between ball and walls (left, right, top)
    static bool detect_ball_walls(const Ball& ball);
    
    // Handle collision response for ball and paddle
    static void handle_ball_paddle_collision(Ball& ball, const Paddle& paddle);
    
    // Handle collision response for ball and brick
    static void handle_ball_brick_collision(Ball& ball, Brick& brick);
};

#endif // COLLISION_H