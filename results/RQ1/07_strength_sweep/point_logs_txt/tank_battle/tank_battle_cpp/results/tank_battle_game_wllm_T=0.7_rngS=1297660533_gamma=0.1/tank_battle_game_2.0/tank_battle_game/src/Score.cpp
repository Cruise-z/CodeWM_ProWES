#include "Score.h"

Score::Score() : score_(0) {
    // Constructor initializes score to zero
}

void Score::update(int tanks_destroyed) {
    // Update score based on number of tanks destroyed
    score_ += tanks_destroyed * kPointsPerTank_;
}

int Score::get_score() const {
    // Return the current score
    return score_;
}