#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior of a tank including its position
 * and the ability to fire projectiles.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at the origin (0, 0).
     */
    Tank();

    /**
     * @brief Destroy the Tank object.
     */
    ~Tank();

    /**
     * @brief Move the tank to a new position.
     * 
     * @param x The new x coordinate
     * @param y The new y coordinate
     */
    void move(int x, int y);

    /**
     * @brief Get the current position of the tank.
     * 
     * @return A struct containing the x and y coordinates
     */
    struct Position {
        int x;
        int y;
    };
    
    Position get_position() const;

    /**
     * @brief Fire a projectile from the tank's current position.
     * 
     * @return A pointer to the newly created projectile
     */
    class Projectile* fire();

private:
    Position position_;  ///< Current position of the tank
};

#endif // TANK_H