"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence creates a horizontal line of five X's starting at (7, 0),
    followed by four more moves to complete the win on the ninth move.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Initialize game with default 15x15 board and X going first
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal win:
    # X places at (7, 0) through (7, 4) forming a line
    # O then blocks at (7, 5) and (7, 6) 
    # X places at (7, 7) and (7, 8) to extend the line
    
    # Turn 1: X at (7, 0)
    game.move(7, 0)
    
    # Turn 2: O at (7, 5)
    game.move(7, 5)
    
    # Turn 3: X at (7, 1)
    game.move(7, 1)
    
    # Turn 4: O at (7, 6)
    game.move(7, 6)
    
    # Turn 5: X at (7, 2)
    game.move(7, 2)
    
    # Turn 6: O at (7, 7)
    game.move(7, 7)
    
    # Turn 7: X at (7, 3)
    game.move(7, 3)
    
    # Turn 8: O at (7, 8)
    game.move(7, 8)
    
    # Turn 9: X at (7, 4) completes the line of 5 and wins
    game.move(7, 4)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")