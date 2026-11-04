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
 * @brief Tank entity class
 * 
 * This class represents a tank in the game with basic movement and firing capabilities.
 * It encapsulates the tank's position and provides methods for moving and firing projectiles.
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
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void move(float x, float y);

    /**
     * @brief Get the current position of the tank
     * 
     * @return Position Current position of the tank
     */
    Position get_position() const;

    /**
     * @brief Fire a projectile from the tank's current position
     * 
     * @return Position Position where the projectile was fired from
     */
    Position fire() const;

private:
    Position position_;  ///< Current position of the tank
};

#endif // TANK_H