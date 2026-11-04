#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * This class encapsulates the behavior of a tank including movement and firing capabilities.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank instance.
     * 
     * Initializes the tank at position 0.
     */
    Tank();

    /**
     * @brief Moves the tank by the specified distance.
     * 
     * @param distance The distance to move the tank. Positive values move right,
     *                 negative values move left.
     */
    void move(int distance);

    /**
     * @brief Fires a projectile from the tank.
     * 
     * @return A new Projectile instance fired from the current tank position.
     */
    class Projectile fire();

    /**
     * @brief Gets the current position of the tank.
     * 
     * @return The x-coordinate position of the tank.
     */
    int get_position() const;

private:
    int position_;  //!< The current x-coordinate position of the tank.
};

#endif // TANK_H