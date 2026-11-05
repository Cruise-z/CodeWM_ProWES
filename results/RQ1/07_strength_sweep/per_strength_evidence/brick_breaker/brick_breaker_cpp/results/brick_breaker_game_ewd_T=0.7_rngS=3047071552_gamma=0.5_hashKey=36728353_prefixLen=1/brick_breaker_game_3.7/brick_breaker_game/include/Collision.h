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
    bool detectBallPaddle(const Ball& ball, const Paddle& paddle) const;

    /**
     * Detects collision between ball and brick
     * @param ball Reference to the ball object
     * @param brick Reference to the brick object
     * @return true if collision occurs, false otherwise
     */
    bool detectBallBrick(const Ball& ball, const Brick& brick) const;

    /**
     * Detects collision between ball and walls (left, right, top)
     * @param ball Reference to the ball object
     * @param screenWidth Width of the screen
     * @param screenHeight Height of the screen
     * @return true if collision with walls occurs, false otherwise
     */
    bool detectBallWalls(const Ball& ball, float screenWidth, float screenHeight) const;
};

#endif // COLLISION_H