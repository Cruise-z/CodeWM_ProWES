#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

class Collision {
public:
    /**
     * Detects collision between two objects.
     * 
     * @param ball The ball object
     * @param paddle The paddle object
     * @return true if collision occurs, false otherwise
     */
    static bool detect(const Ball& ball, const Paddle& paddle);
    
    /**
     * Detects collision between ball and brick.
     * 
     * @param ball The ball object
     * @param brick The brick object
     * @return true if collision occurs, false otherwise
     */
    static bool detect(const Ball& ball, const Brick& brick);
};

#endif // COLLISION_H