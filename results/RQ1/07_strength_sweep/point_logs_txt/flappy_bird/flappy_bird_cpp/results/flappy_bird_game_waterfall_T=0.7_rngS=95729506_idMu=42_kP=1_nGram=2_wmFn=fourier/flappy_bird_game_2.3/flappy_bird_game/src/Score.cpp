#include "Score.h"

Score::Score(int initial_value) : value_(initial_value) {}

void Score::update() {
    value_++;
}

int Score::getValue() const {
    return value_;
}