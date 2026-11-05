#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior of a tank including its position
 * and movement capabilities. It provides methods for moving the tank and
 * firing projectiles.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank object.
     * 
     * Initializes the tank at position 0.
     */
    Tank();

    /**
     * @brief Moves the tank forward by one unit.
     * 
     * Updates the tank's position to simulate forward movement.
     */
    void move();

    /**
     * @brief Gets the current position of the tank.
     * 
     * @return The x-coordinate position of the tank.
     */
    int get_position() const;

    /**
     * @brief Fires a projectile from the tank.
     * 
     * Creates and returns a new projectile at the tank's current position.
     * 
     * @return A pointer to the newly created projectile.
     */
    class Projectile* fire() const;

private:
    int position_;  ///< The x-coordinate position of the tank
};

#endif // TANK_H