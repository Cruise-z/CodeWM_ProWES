#ifndef TICTACTOE_PLAYER_H
#define TICTACTOE_PLAYER_H

class Player {
public:
    // Constructor
    Player();
    
    // Destructor
    ~Player();
    
    // Place a mark at the specified position
    // Returns true if placement was successful, false otherwise
    bool place_mark(int position);

private:
    // Player identifier (could be X or O)
    char player_id_;
};

#endif // TICTACTOE_PLAYER_H