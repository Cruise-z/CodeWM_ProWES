#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the game score.
 * 
 * The Score class keeps track of the player's score and provides methods
 * to update and retrieve the current score.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score instance with zero initial score.
     */
    Score();

    /**
     * @brief Destroys the Score instance.
     */
    ~Score();

    /**
     * @brief Updates the score by adding the specified points.
     * 
     * @param points The number of points to add to the current score.
     */
    void update(int points);

    /**
     * @brief Gets the current score.
     * 
     * @return The current score as an integer.
     */
    int get_score() const;

private:
    int score_; //!< The current score
};

#endif // SCORE_H