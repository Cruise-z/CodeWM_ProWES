#ifndef BIRD_H
#define BIRD_H

/**
 * @brief Bird class represents the flappy bird entity in the game.
 * 
 * This class encapsulates the behavior and state of the bird,
 * including its position, velocity, and flapping mechanics.
 */
class Bird {
public:
    /**
     * @brief Construct a new Bird object with default parameters.
     */
    Bird();

    /**
     * @brief Perform a flap action, changing the bird's velocity.
     * 
     * This method simulates the bird flapping its wings, which causes
     * an upward impulse to the bird's velocity.
     */
    void flap();

    /**
     * @brief Update the bird's position based on gravity and velocity.
     * 
     * This method should be called each frame to update the bird's position
     * according to physics rules.
     */
    void fall();

    /**
     * @brief Get the current Y position of the bird.
     * 
     * @return float The Y coordinate of the bird's position.
     */
    float getY() const;

    /**
     * @brief Get the current velocity of the bird.
     * 
     * @return float The vertical velocity of the bird.
     */
    float getVelocity() const;

private:
    static constexpr float INITIAL_Y = 300.0f;    ///< Initial Y position of the bird
    static constexpr float GRAVITY = 0.5f;        ///< Gravity acceleration
    static constexpr float FLAP_FORCE = -8.0f;    ///< Upward force when flapping
    static constexpr float TERMINAL_VELOCITY = 10.0f; ///< Maximum falling speed

    float y_position;    ///< Current Y coordinate of the bird
    float velocity;      ///< Current vertical velocity of the bird
};

#endif // BIRD_H