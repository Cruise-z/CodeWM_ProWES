#include "Score.h"

Score::Score()
    : score_(0) {}

Score::~Score() = default;

std::string Score::update(uint32_t points) {
    score_ += points;
    return "Score updated";
}

uint32_t Score::getScore() const {
    return score_;
}

std::string Score::reset() {
    score_ = 0;
    return "Score reset";
}