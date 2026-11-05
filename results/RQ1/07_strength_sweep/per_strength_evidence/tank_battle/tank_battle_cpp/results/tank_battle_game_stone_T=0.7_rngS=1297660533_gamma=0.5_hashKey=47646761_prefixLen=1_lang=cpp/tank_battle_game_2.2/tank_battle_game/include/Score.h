#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score object with zero points.
     */
    Score();

    /**
     * @brief Updates the score based on the number of tanks destroyed.
     * @param tanks_destroyed The number of tanks destroyed in the last action.
     */
    void update(int tanks_destroyed);

    /**
     * @brief Gets the current score.
     * @return The current score as an integer.
     */
    int get_score() const;

private:
    int score_;
};

#endif // SCORE_H