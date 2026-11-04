#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior and state of a tank,
 * including its position and movement capabilities.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at origin (0, 0).
     */
    Tank();

    /**
     * @brief Construct a new Tank object at specified position.
     * 
     * @param x Initial x-coordinate
     * @param y Initial y-coordinate
     */
    Tank(int x, int y);

    /**
     * @brief Destroy the Tank object.
     */
    ~Tank();

    /**
     * @brief Move the tank to a new position.
     * 
     * @param x New x-coordinate
     * @param y New y-coordinate
     */
    void move(int x, int y);

    /**
     * @brief Get the current position of the tank.
     * 
     * @return Position as a pair of integers (x, y)
     */
    std::pair<int, int> get_position() const;

    /**
     * @brief Fire a projectile from the tank's current position.
     * 
     * @param target_x Target x-coordinate for the projectile
     * @param target_y Target y-coordinate for the projectile
     * @return Pointer to the newly created projectile
     */
    class Projectile* fire(int target_x, int target_y);

private:
    // Tank's current position
    std::pair<int, int> position_;
};

#endif // TANK_H