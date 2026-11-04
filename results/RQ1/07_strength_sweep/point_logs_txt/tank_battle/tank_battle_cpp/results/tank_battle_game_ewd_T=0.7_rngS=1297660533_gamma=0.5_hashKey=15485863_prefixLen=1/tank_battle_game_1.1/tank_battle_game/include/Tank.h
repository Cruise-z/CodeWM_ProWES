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
     * @brief Move the tank to a new position
     * 
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void move(int x, int y);

    /**
     * @brief Fire a projectile from the tank
     * 
     * @return Projectile* Pointer to the newly created projectile
     */
    class Projectile* fire();

    /**
     * @brief Get the current x position of the tank
     * 
     * @return int X coordinate
     */
    int getX() const;

    /**
     * @brief Get the current y position of the tank
     * 
     * @return int Y coordinate
     */
    int getY() const;

    /**
     * @brief Set the position of the tank
     * 
     * @param x X coordinate
     * @param y Y coordinate
     */
    void setPosition(int x, int y);

private:
    int x_; ///< X coordinate of the tank
    int y_; ///< Y coordinate of the tank
};

#endif // TANK_H