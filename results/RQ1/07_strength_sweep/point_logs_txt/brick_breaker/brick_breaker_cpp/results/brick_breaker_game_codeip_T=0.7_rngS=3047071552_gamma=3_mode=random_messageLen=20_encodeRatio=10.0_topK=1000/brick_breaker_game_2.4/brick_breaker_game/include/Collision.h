#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

class Collision {
public:
    /**
     * Detects collision between two objects.
     * @param ball The ball object
     * @param paddle The paddle object
     * @return True if collision occurs, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;
    
    /**
     * Detects collision between two objects.
     * @param ball The ball object
     * @param brick The brick object
     * @return True if collision occurs, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;
};

#endif // COLLISION_H