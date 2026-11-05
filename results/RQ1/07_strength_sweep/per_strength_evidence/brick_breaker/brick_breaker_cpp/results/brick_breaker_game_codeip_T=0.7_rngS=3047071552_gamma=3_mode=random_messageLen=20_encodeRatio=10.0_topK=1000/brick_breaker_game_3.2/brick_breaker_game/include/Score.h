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
     * @brief Update the score when a brick is destroyed
     * @param points Points to add to the score
     * @return std::string Update status message
     */
    std::string update(uint32_t points);

    /**
     * @brief Get the current score
     * @return uint32_t Current score
     */
    uint32_t getScore() const;

    /**
     * @brief Reset the score to zero
     * @return std::string Reset status message
     */
    std::string reset();

private:
    // Current score
    uint32_t score_;
};

#endif // SCORE_H