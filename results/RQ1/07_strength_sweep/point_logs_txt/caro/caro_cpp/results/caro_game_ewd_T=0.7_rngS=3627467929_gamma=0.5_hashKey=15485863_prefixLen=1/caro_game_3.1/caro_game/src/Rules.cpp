#include "Rules.h"

Rules::Rules() = default;

Rules::~Rules() = default;

bool Rules::check_win() {
    // In a complete implementation, this would check the actual board state
    // For now, we'll return false as the default behavior
    // A real implementation would need to examine the board to detect wins
    return false;
}