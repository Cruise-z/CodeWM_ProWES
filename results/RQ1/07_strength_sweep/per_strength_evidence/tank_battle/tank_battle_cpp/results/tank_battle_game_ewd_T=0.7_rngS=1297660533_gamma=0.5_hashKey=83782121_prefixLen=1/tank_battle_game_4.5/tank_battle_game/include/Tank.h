#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * This class encapsulates the behavior of a tank including movement and firing projectiles.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank instance.
     */
    Tank();

    /**
     * @brief Moves the tank forward.
     * 
     * This method updates the tank's position based on its current direction and speed.
     */
    void move();

    /**
     * @brief Fires a projectile from the tank.
     * 
     * Creates and returns a new projectile at the tank's current position.
     * 
     * @return A pointer to the newly created projectile.
     */
    class Projectile* fire();

    /**
     * @brief Gets the x-coordinate of the tank's position.
     * 
     * @return The x-coordinate of the tank's current position.
     */
    int get_position_x() const;

    /**
     * @brief Gets the y-coordinate of the tank's position.
     * 
     * @return The y-coordinate of the tank's current position.
     */
    int get_position_y() const;

private:
    int x_;      ///< X-coordinate of the tank's position
    int y_;      ///< Y-coordinate of the tank's position
    int direction_; ///< Direction the tank is facing (in degrees)
};

#endif // TANK_H