#ifndef PLAYER_H
#define PLAYER_H

// Forward declaration to avoid unnecessary includes
class Player {
public:
    // Constructor
    Player();
    
    // Destructor
    ~Player();
    
    // Place a mark at the specified position
    // Parameters:
    //   position: the position where the mark should be placed (0-8 for a 3x3 board)
    // Returns:
    //   true if the mark was placed successfully, false otherwise
    bool place_mark(int position);

private:
    // Player's mark (could be 'X' or 'O')
    char mark_;
};

#endif // PLAYER_H