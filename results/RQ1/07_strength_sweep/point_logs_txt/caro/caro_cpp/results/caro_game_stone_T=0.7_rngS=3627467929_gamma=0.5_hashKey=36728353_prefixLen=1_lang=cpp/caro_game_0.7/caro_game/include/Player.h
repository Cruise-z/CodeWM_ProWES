#ifndef PLAYER_H
#define PLAYER_H

class Player {
public:
    Player();
    ~Player();
    
    void place_mark(int position);
    
private:
    // Player's marks storage
    // Using a simple array to track positions marked by this player
    // Assuming a 3x3 board, positions 0-8
    bool marks_[9] = {false}; // Initialize all positions as unmarked
};

#endif // PLAYER_H