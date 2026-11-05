#ifndef SCORE_H
#define SCORE_H

#include <string>
#include <cstdint>

/**
 * @brief Score class handles the scoring logic in the game.
 *        It keeps track of the player's score and provides methods to update it.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of 0.
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score based on the given points.
     * @param points The number of points to add to the current score
     * @return std::string Status message indicating the result of the update
     */
    std::string update(int32_t points);

    /**
     * @brief Get the current score.
     * @return int32_t The current score
     */
    int32_t get_score() const;

    /**
     * @brief Reset the score to zero.
     * @return std::string Status message indicating the result of the reset
     */
    std::string reset();

private:
    // Current score
    int32_t score_;
};

#endif // SCORE_H