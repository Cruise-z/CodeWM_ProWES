#ifndef TANK_H
#define TANK_H

#include <memory>

class Projectile;

/**
 * @brief Represents a tank entity in the game
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at given position
     * @param x X coordinate of tank position
     * @param y Y coordinate of tank position
     */
    Tank(int x, int y);

    /**
     * @brief Destroy the Tank object
     */
    ~Tank();

    /**
     * @brief Move the tank to a new position
     * @param dx Change in x coordinate
     * @param dy Change in y coordinate
     */
    void move(int dx, int dy);

    /**
     * @brief Fire a projectile from the tank
     * @return Pointer to the newly created projectile
     */
    std::unique_ptr<Projectile> fire();

    /**
     * @brief Get the current x coordinate of the tank
     * @return X coordinate
     */
    int get_x() const;

    /**
     * @brief Get the current y coordinate of the tank
     * @return Y coordinate
     */
    int get_y() const;

private:
    int x_; /**< Current x coordinate */
    int y_; /**< Current y coordinate */
};

#endif // TANK_H