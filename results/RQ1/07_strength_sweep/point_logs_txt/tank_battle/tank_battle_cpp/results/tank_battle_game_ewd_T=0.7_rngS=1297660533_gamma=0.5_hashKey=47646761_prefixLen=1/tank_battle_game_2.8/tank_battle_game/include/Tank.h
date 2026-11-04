#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object
     */
    Tank();

    /**
     * @brief Destroy the Tank object
     */
    ~Tank();

    /**
     * @brief Move the tank by the specified delta
     * @param delta The amount to move the tank (positive = right, negative = left)
     */
    void move(int delta);

    /**
     * @brief Get the current position of the tank
     * @return The x-coordinate of the tank's position
     */
    int get_position() const;

    /**
     * @brief Fire a projectile from the tank
     * @return Pointer to the newly created projectile
     */
    class Projectile* fire();

private:
    int position_;  ///< The x-coordinate of the tank's position
};

#endif // TANK_H