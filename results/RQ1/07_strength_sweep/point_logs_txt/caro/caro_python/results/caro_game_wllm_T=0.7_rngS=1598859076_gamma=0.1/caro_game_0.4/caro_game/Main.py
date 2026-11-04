"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence creates a horizontal line of five X's starting at (7, 3),
    then places O's to block and create a potential win for X on the ninth move.
    This results in X winning after exactly nine moves.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical nine-move sequence
    # Moves for X (first player): (7,3), (7,4), (7,5), (7,6), (7,7)
    # Moves for O (second player): (6,3), (8,3), (6,4), (8,4), (6,5)
    # Final move by X: (7,8) - this completes a horizontal line of 5 X's
    
    # Move 1: X at (7,3)
    game.move(7, 3)
    
    # Move 2: O at (6,3)
    game.move(6, 3)
    
    # Move 3: X at (7,4)
    game.move(7, 4)
    
    # Move 4: O at (8,3)
    game.move(8, 3)
    
    # Move 5: X at (7,5)
    game.move(7, 5)
    
    # Move 6: O at (6,4)
    game.move(6, 4)
    
    # Move 7: X at (7,6)
    game.move(7, 6)
    
    # Move 8: O at (8,4)
    game.move(8, 4)
    
    # Move 9: X at (7,7) - this creates a horizontal line of 5 X's (7,3) through (7,7)
    game.move(7, 7)
    
    # At this point, the game should be in X_WON status
    return game

if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")