#ifndef TANK_H
#define TANK_H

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
     */
    void fire();

private:
    // Tank position and state could be added here if needed
    // For now, keeping it minimal as per the design
};

#endif // TANK_H