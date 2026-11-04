#ifndef TANK_H
#define TANK_H

/**
 * @brief Tank entity representing a game tank with movement and firing capabilities.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at origin (0, 0)
     */
    Tank();

    /**
     * @brief Destroy the Tank object
     */
    ~Tank();

    /**
     * @brief Move the tank to a new position
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void move(float x, float y);

    /**
     * @brief Get the current x coordinate of the tank
     * @return Current x coordinate
     */
    float get_x() const;

    /**
     * @brief Get the current y coordinate of the tank
     * @return Current y coordinate
     */
    float get_y() const;

    /**
     * @brief Fire a projectile from the tank
     * @return Pointer to the newly created projectile
     */
    class Projectile* fire();

private:
    float x_;  //!< Current x coordinate
    float y_;  //!< Current y coordinate
};

#endif // TANK_H