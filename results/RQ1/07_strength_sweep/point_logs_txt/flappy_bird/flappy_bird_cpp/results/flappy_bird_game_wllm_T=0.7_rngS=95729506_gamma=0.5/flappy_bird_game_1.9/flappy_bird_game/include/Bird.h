#ifndef BIRD_H
#define BIRD_H

/**
 * @brief Bird entity class
 * 
 * This class represents the bird in the Flappy Bird game,
 * handling its movement and physics.
 */
class Bird {
public:
    /**
     * @brief Construct a new Bird object
     */
    Bird();

    /**
     * @brief Make the bird flap
     * 
     * This method simulates the bird flapping its wings,
     * causing it to move upward.
     */
    void flap();

    /**
     * @brief Make the bird fall due to gravity
     * 
     * This method updates the bird's position based on gravity.
     */
    void fall();

    /**
     * @brief Get the bird's current y position
     * 
     * @return float The bird's y coordinate
     */
    float getYPosition() const;

    /**
     * @brief Get the bird's current velocity
     * 
     * @return float The bird's vertical velocity
     */
    float getVelocity() const;

private:
    float y_position_;  //!< Current y position of the bird
    float velocity_;   //!< Current vertical velocity of the bird
};

#endif // BIRD_H