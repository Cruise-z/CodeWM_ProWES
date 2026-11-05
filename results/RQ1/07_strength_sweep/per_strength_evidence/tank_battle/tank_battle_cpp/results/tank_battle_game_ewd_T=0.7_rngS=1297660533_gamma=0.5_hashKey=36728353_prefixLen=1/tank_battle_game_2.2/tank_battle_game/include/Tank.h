#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank including movement
 * and firing capabilities.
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
     * @brief Move the tank by a given distance
     * 
     * @param distance The distance to move the tank (can be positive or negative)
     */
    void move(int distance);

    /**
     * @brief Fire a projectile from the tank
     * 
     * @return int The position where the projectile was fired from
     */
    int fire();

    /**
     * @brief Get the current position of the tank
     * 
     * @return int The x-coordinate position of the tank
     */
    int get_position() const;

private:
    int position_;  ///< Current x-coordinate position of the tank
};

#endif // TANK_H