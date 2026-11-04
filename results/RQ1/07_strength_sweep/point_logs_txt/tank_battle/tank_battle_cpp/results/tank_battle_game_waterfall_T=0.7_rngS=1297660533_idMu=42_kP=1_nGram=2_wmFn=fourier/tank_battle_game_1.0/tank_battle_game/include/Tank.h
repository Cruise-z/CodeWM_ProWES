#ifndef TANK_H
#define TANK_H

/**
 * @brief Tank represents a game entity that can move and fire projectiles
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
     * @brief Move the tank to a new position
     * 
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void move(int x, int y);

    /**
     * @brief Set the tank's position directly
     * 
     * @param x X coordinate
     * @param y Y coordinate
     */
    void set_position(int x, int y);

    /**
     * @brief Fire a projectile from the tank's current position
     * 
     * @param target_x Target x coordinate
     * @param target_y Target y coordinate
     * @return Projectile* Pointer to the fired projectile
     */
    class Projectile* fire(int target_x, int target_y);

    /**
     * @brief Get the tank's current x position
     * 
     * @return int Current x position
     */
    int get_x() const;

    /**
     * @brief Get the tank's current y position
     * 
     * @return int Current y position
     */
    int get_y() const;

private:
    // Private member variables to store tank's position
    int x_;
    int y_;
};

#endif // TANK_H