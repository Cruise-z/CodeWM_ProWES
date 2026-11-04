#ifndef BIRD_H
#define BIRD_H

/**
 * @brief Represents the bird entity in the Flappy Bird game
 * 
 * The Bird class handles the physics and movement of the bird,
 * including flapping and falling behaviors.
 */
class Bird {
public:
    /**
     * @brief Constructs a new Bird object
     * 
     * Initializes the bird with default position and velocity
     */
    Bird();

    /**
     * @brief Makes the bird flap its wings
     * 
     * This method applies an upward force to the bird,
     * simulating the flapping motion
     */
    void flap();

    /**
     * @brief Updates the bird's position due to gravity
     * 
     * This method should be called each frame to apply gravity
     * and update the bird's vertical position
     */
    void fall();

    /**
     * @brief Gets the current y-position of the bird
     * 
     * @return float The vertical position of the bird
     */
    float getPosition() const;

    /**
     * @brief Gets the current vertical velocity of the bird
     * 
     * @return float The vertical velocity of the bird
     */
    float getVelocity() const;

private:
    float position_;  ///< Current vertical position of the bird
    float velocity_;  ///< Current vertical velocity of the bird
    static constexpr float kGravity_ = 0.5f;     ///< Gravity constant
    static constexpr float kFlapForce_ = -8.0f;  ///< Upward force when flapping
};

#endif // BIRD_H