#ifndef BIRD_H
#define BIRD_H

/**
 * @brief Bird class represents the flappy bird entity in the game.
 * 
 * This class encapsulates the behavior and state of the bird,
 * including its position, velocity, and movement mechanics.
 */
class Bird {
public:
    /**
     * @brief Construct a new Bird object.
     * 
     * Initializes the bird with default starting position and physics properties.
     */
    Bird();

    /**
     * @brief Destroy the Bird object.
     */
    ~Bird();

    /**
     * @brief Make the bird flap its wings.
     * 
     * This method applies an upward impulse to the bird, simulating a flap.
     * It increases the bird's vertical velocity to make it rise.
     */
    void flap();

    /**
     * @brief Update the bird's position based on gravity and velocity.
     * 
     * This method should be called every frame to update the bird's physics.
     */
    void fall();

    /**
     * @brief Get the current Y position of the bird.
     * 
     * @return float The bird's current vertical position.
     */
    float getY() const;

    /**
     * @brief Get the current vertical velocity of the bird.
     * 
     * @return float The bird's current vertical velocity.
     */
    float getVelocity() const;

private:
    static constexpr float INITIAL_Y = 250.0f;     ///< Initial Y position of the bird
    static constexpr float GRAVITY = 0.5f;         ///< Gravity acceleration
    static constexpr float FLAP_FORCE = -8.0f;     ///< Upward force when flapping
    static constexpr float MAX_FALL_SPEED = 10.0f; ///< Maximum speed at which the bird can fall
    
    float y_position;    ///< Current vertical position of the bird
    float velocity;      ///< Current vertical velocity of the bird
};

#endif // BIRD_H