#ifndef TANK_H
#define TANK_H

/**
 * @brief Tank entity representing a player-controlled tank in the game
 * 
 * This class encapsulates the behavior of a tank including movement and firing projectiles.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at specified position
     * 
     * @param x Initial x coordinate of the tank
     * @param y Initial y coordinate of the tank
     */
    Tank(int x, int y);

    /**
     * @brief Move the tank in a specified direction
     * 
     * @param dx Change in x coordinate
     * @param dy Change in y coordinate
     */
    void move(int dx, int dy);

    /**
     * @brief Fire a projectile from the tank
     * 
     * @return Pointer to the newly created projectile
     */
    class Projectile* fire();

    /**
     * @brief Get the current x coordinate of the tank
     * 
     * @return int Current x coordinate
     */
    int getX() const;

    /**
     * @brief Get the current y coordinate of the tank
     * 
     * @return int Current y coordinate
     */
    int getY() const;

private:
    int x_;  ///< Current x coordinate of the tank
    int y_;  ///< Current y coordinate of the tank
};

#endif // TANK_H