#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior of a tank including its position
 * and movement capabilities. It provides methods for moving the tank and
 * firing projectiles.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object.
     * 
     * Initializes the tank at position 0.
     */
    Tank();

    /**
     * @brief Move the tank to a new position.
     * 
     * @param position The new position to move the tank to.
     */
    void move(int position);

    /**
     * @brief Get the current position of the tank.
     * 
     * @return int The current position of the tank.
     */
    int get_position() const;

private:
    int position_;  ///< The current position of the tank.
};

#endif // TANK_H