#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior of a tank including movement
 * and firing capabilities. It maintains the tank's position and provides
 * methods to control its actions.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank instance.
     * 
     * Initializes the tank at position 0.
     */
    Tank();

    /**
     * @brief Moves the tank forward.
     * 
     * Increases the tank's position by 1 unit.
     */
    void move();

    /**
     * @brief Fires a projectile from the tank.
     * 
     * Creates and launches a projectile from the current tank position.
     * 
     * @return The position where the projectile was fired from.
     */
    int fire();

    /**
     * @brief Gets the current position of the tank.
     * 
     * @return The x-coordinate position of the tank.
     */
    int get_position() const;

private:
    int position_;  ///< The current x-coordinate position of the tank
};

#endif // TANK_H