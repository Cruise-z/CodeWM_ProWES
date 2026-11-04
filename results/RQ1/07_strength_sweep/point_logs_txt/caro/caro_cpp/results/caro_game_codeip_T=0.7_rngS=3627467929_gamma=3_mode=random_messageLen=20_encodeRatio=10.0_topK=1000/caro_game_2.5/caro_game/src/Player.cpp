#include "Player.h"

// Since Player is an abstract base class, we don't need to implement any methods here
// The pure virtual function place_mark is declared in the header file
// Any concrete implementation of Player would override this method
// For this exercise, we'll leave this file empty as it's just a declaration
// In a real implementation, you might have something like:

// class ConcretePlayer : public Player {
// public:
//     void place_mark(int position) override {
//         // Implementation for placing a mark
//     }
// };