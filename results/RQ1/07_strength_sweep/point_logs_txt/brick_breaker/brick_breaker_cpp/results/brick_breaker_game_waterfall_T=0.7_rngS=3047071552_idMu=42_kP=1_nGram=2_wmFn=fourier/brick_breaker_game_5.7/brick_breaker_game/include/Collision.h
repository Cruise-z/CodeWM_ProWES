#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

class Collision {
public:
    /**
     * Detects collision between ball and paddle
     * @param ball Reference to the ball object
     * @param paddle Reference to the paddle object
     * @return true if collision detected, false otherwise
     */
    static bool detectBallPaddle(const Ball& ball, const Paddle& paddle);
    
    /**
     * Detects collision between ball and brick
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return true if collision detected, false otherwise
     */
    static bool detectBallBrick(const Ball& ball, const Brick& brick);
    
    /**
     * Handles the collision response when ball hits paddle
     * @param ball Reference to the ball object
     * @param paddle Reference to the paddle object
     */
    static void handleBallPaddleCollision(Ball& ball, const Paddle& paddle);
    
    /**
     * Handles the collision response when ball hits brick
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     */
    static void handleBallBrickCollision(Ball& ball, Brick& brick);
};

#endif // COLLISION_H