"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Construct game with default 15x15 board and X as first player
    game = CaroGame()
    
    #Canonical nine-move horizontal win sequence (row 7, cols 0-8)
    # Move 1: X at (7, 0)
    game.move(7, 0)
    # Move 2: O at (7, 1) 
    game.move(7, 1)
    # Move 3: X at (7, 2)
    game.move(7, 2)
    # Move 4: O at (7, 3)
    game.move(7, 3)
    # Move 5: X at (7, 4)
    game.move(7, 4)
    # Move 6: O at (7, 5)
    game.move(7, 5)
    # Move 7: X at (7, 6)
    game.move(7, 6)
    # Move 8: O at (7, 7)
    game.move(7, 7)
    # Move 9: X at (7, 8) - X wins horizontally
    game.move(7, 8)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final game status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")