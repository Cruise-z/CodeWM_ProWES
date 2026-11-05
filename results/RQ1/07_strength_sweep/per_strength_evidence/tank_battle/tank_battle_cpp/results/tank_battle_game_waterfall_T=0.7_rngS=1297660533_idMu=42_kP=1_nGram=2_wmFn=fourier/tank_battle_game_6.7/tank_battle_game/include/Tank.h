#ifndef TANK_H
#define TANK_H

/**
 * @brief Simple structure to represent a 2D position
 */
struct Position {
    float x;
    float y;
};

/**
 * @brief Tank entity representing a game tank
 * 
 * This class encapsulates the behavior of a tank including movement
 * and firing projectiles.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at origin (0, 0)
     */
    Tank();

    /**
     * @brief Move the tank to a new position
     * 
     * @param dx Change in x coordinate
     * @param dy Change in y coordinate
     */
    void move(float dx, float dy);

    /**
     * @brief Get the current position of the tank
     * 
     * @return Position Current position of the tank
     */
    Position get_position() const;

    /**
     * @brief Fire a projectile from the tank
     * 
     * @return Projectile* Pointer to the newly created projectile
     */
    class Projectile* fire();

private:
    Position position_;  ///< Current position of the tank
};

#endif // TANK_H