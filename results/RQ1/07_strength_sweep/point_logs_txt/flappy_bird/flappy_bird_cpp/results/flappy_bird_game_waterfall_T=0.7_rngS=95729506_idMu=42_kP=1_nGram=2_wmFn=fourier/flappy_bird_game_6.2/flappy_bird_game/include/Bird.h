#ifndef BIRD_H
#define BIRD_H

/**
 * @brief Bird class represents the bird entity in the Flappy Bird game
 * 
 * This class manages the bird's position, velocity, and movement mechanics
 * including flapping and gravitational fall.
 */
class Bird {
public:
    /**
     * @brief Construct a new Bird object
     * 
     * Initializes the bird with default starting position and physics parameters
     */
    Bird();

    /**
     * @brief Make the bird flap upward
     * 
     * Applies an upward impulse to the bird's velocity, simulating wing flapping
     */
    void flap();

    /**
     * @brief Update the bird's position based on gravity and velocity
     * 
     * Applies gravitational acceleration to the bird's velocity and updates its position
     */
    void fall();

    /**
     * @brief Get the current Y position of the bird
     * 
     * @return float The vertical position of the bird
     */
    float getY() const;

    /**
     * @brief Get the current Y velocity of the bird
     * 
     * @return float The vertical velocity of the bird
     */
    float getVelocity() const;

private:
    static constexpr float INITIAL_Y = 250.0f;     ///< Initial Y position of the bird
    static constexpr float GRAVITY = 0.5f;         ///< Acceleration due to gravity
    static constexpr float FLAP_FORCE = -8.0f;     ///< Upward force applied when flapping
    static constexpr float TERMINAL_VELOCITY = 10.0f; ///< Maximum falling speed

    float y_position;    ///< Current vertical position
    float velocity;      ///< Current vertical velocity
};

#endif // BIRD_H