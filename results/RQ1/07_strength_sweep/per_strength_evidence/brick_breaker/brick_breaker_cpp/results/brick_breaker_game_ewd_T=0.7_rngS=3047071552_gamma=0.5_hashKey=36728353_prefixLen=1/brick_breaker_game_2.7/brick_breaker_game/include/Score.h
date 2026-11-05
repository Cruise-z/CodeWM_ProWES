#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int points;

public:
    /**
     * Constructor for Score class
     * Initializes points to 0
     */
    Score();

    /**
     * Updates the score by adding the specified points
     * @param amount The number of points to add
     */
    void update(int amount);

    /**
     * Gets the current score
     * @return The current points
     */
    int getPoints() const;
};

#endif // SCORE_H