#ifndef TANK_H
#define TANK_H

/**
 * @brief Simple structure to represent a 2D position
 */
struct Position {
    int x;
    int y;
};

/**
 * @brief Tank entity class
 * 
 * This class represents a tank in the game with movement and firing capabilities.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at origin (0, 0)
     */
    Tank();

    /**
     * @brief Destroy the Tank object
     */
    ~Tank();

    /**
     * @brief Move the tank to a new position
     * 
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void move(int x, int y);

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
    Position position_;  //!< Current position of the tank
};

#endif // TANK_H