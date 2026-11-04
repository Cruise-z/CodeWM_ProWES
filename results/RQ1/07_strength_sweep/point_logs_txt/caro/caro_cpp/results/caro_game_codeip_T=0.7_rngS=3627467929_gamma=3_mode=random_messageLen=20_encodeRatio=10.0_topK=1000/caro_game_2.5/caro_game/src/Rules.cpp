#include "Rules.h"

// Since Rules is an abstract base class, we don't need to implement any methods here
// The pure virtual function check_win is declared in the header file
// Any concrete implementation of Rules would override this method
// For this exercise, we'll leave this file empty as it's just a declaration
// In a real implementation, you might have something like:

// class ConcreteRules : public Rules {
// public:
//     bool check_win() override {
//         // Implementation for checking win condition
//         // This would typically examine the game board state
//         return false; // Placeholder return
//     }
// };