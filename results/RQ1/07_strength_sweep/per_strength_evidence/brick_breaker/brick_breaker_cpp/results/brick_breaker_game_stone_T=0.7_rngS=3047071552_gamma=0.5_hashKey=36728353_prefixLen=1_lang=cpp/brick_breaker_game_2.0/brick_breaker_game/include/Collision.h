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
     * @return true if collision occurs, false otherwise
     */
    static bool detectBallPaddle(const Ball& ball, const Paddle& paddle);
    
    /**
     * Detects collision between ball and brick
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return true if collision occurs, false otherwise
     */
    static bool detectBallBrick(const Ball& ball, const Brick& brick);
    
    /**
     * Detects collision between ball and walls
     * @param ball Reference to the ball object
     * @param screenWidth Width of the screen
     * @param screenHeight Height of the screen
     * @return true if collision with wall occurs, false otherwise
     */
    static bool detectBallWall(const Ball& ball, float screenWidth, float screenHeight);
};

#endif // COLLISION_H