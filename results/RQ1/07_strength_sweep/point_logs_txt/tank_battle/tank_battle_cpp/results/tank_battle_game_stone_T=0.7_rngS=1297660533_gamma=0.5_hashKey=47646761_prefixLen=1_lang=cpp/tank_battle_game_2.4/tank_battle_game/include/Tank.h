#ifndef TANK_H
#define TANK_H

class Projectile;

/**
 * @brief Represents a tank entity in the game
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank object
     */
    Tank();

    /**
     * @brief Moves the tank
     */
    void move();

    /**
     * @brief Fires a projectile from the tank
     * @return Pointer to the created projectile
     */
    Projectile* fire();

    /**
     * @brief Checks if the tank is active
     * @return true if tank is active, false otherwise
     */
    bool is_active() const;

private:
    bool active_;
};

#endif // TANK_H