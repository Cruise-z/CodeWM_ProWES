#ifndef PLAYER_H
#define PLAYER_H

// Forward declaration to avoid circular dependency
class Rules;

class Player {
public:
    // Constructor
    Player();
    
    // Destructor
    ~Player();
    
    // Place a mark at the specified position
    void place_mark(int position);

private:
    // Internal representation of the player's marks
    // Using a simple array to track positions marked by this player
    // In a real implementation, this would likely be more sophisticated
    static const int BOARD_SIZE = 9;
    bool marks_[BOARD_SIZE];
};

#endif // PLAYER_H