#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object
     * 
     * @param x Initial x position
     * @param y Initial y position
     */
    Tank(int x = 0, int y = 0);

    /**
     * @brief Destroy the Tank object
     */
    ~Tank();

    /**
     * @brief Move the tank by specified offsets
     * 
     * @param dx Change in x position
     * @param dy Change in y position
     */
    void move(int dx, int dy);

    /**
     * @brief Fire a projectile from the tank's position
     * 
     * @return Projectile* Pointer to the newly created projectile
     */
    class Projectile* fire();

    /**
     * @brief Get the current x position of the tank
     * 
     * @return int X position
     */
    int get_x() const;

    /**
     * @brief Get the current y position of the tank
     * 
     * @return int Y position
     */
    int get_y() const;

private:
    int x_;  ///< Current x position
    int y_;  ///< Current y position
};

#endif // TANK_H