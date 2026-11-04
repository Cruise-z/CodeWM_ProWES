#ifndef TANK_H
#define TANK_H

/**
 * @brief Tank represents a game entity that can move and fire projectiles.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at the specified position
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    Tank(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Move the tank by a given offset
     * 
     * @param dx Change in x coordinate
     * @param dy Change in y coordinate
     */
    void move(float dx, float dy);

    /**
     * @brief Fire a projectile from the tank's current position
     * 
     * @return Projectile* Pointer to the newly created projectile
     */
    class Projectile* fire();

    /**
     * @brief Get the current x coordinate of the tank
     * 
     * @return float X coordinate
     */
    float get_x() const;

    /**
     * @brief Get the current y coordinate of the tank
     * 
     * @return float Y coordinate
     */
    float get_y() const;

private:
    float x_;
    float y_;
};

#endif // TANK_H