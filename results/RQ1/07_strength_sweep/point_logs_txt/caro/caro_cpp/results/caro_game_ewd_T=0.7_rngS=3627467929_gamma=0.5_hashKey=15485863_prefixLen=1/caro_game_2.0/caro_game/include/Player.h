#ifndef TICTACTOE_PLAYER_H
#define TICTACTOE_PLAYER_H

// Forward declaration to avoid circular dependency
class Player {
public:
    // Place a mark at the specified position
    // Position should be between 0 and 8 (inclusive) representing board positions
    void place_mark(int position);
    
    // Default constructor
    Player();
    
    // Destructor
    ~Player();
};

#endif // TICTACTOE_PLAYER_H