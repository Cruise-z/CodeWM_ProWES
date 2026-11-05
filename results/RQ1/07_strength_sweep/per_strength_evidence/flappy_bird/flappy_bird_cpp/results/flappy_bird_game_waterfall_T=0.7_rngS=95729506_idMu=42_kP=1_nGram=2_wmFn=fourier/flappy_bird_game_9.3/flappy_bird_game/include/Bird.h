#ifndef BIRD_H
#define BIRD_H

/**
 * @brief Bird class represents the flappy bird entity in the game.
 * 
 * This class manages the bird's position, velocity, and movement mechanics
 * including flapping and gravitational fall.
 */
class Bird {
public:
    /**
     * @brief Construct a new Bird object with default parameters
     */
    Bird();

    /**
     * @brief Perform a flap action, changing the bird's velocity
     * 
     * This method simulates the bird flapping its wings, which increases
     * the bird's upward velocity.
     */
    void flap();

    /**
     * @brief Update the bird's position based on physics
     * 
     * Applies gravity to the bird's velocity and updates its Y position
     * accordingly. This method should be called every frame.
     */
    void fall();

    /**
     * @brief Get the current Y position of the bird
     * 
     * @return double The bird's Y coordinate
     */
    double GetY() const;

    /**
     * @brief Get the current velocity of the bird
     * 
     * @return double The bird's vertical velocity
     */
    double GetVelocity() const;

private:
    static constexpr double GRAVITY = 0.5;      ///< Acceleration due to gravity
    static constexpr double FLAP_FORCE = -8.0;  ///< Upward force when flapping
    static constexpr double INITIAL_Y = 250.0;  ///< Initial Y position
    
    double y_position;    ///< Current Y coordinate of the bird
    double velocity;      ///< Current vertical velocity of the bird
};

#endif // BIRD_H