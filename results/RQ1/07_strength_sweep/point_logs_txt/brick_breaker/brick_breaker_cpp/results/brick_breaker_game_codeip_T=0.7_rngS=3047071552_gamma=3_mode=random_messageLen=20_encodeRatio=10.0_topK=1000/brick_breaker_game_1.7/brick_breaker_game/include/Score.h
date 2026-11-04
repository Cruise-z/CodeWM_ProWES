#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int value_;

public:
    /**
     * Constructs a new Score object with initial value of 0
     */
    Score();

    /**
     * Updates the score by adding the given points
     * @param points The points to add to the current score
     */
    void update(int points);

    /**
     * Gets the current score value
     * @return The current score
     */
    int getValue() const;
};

#endif // SCORE_H