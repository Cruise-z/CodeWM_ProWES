"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to produce a horizontal win for Player X on the ninth move.
    Moves are:
    1. X at (7, 5)
    2. O at (7, 4) 
    3. X at (7, 6)
    4. O at (7, 3)
    5. X at (7, 7)
    6. O at (7, 2)
    7. X at (7, 8)
    8. O at (7, 1)
    9. X at (7, 9) - wins
    
    Returns:
        The game state after nine moves, which should have X_WON status.
    """
    # Construct game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    moves = [
        (7, 5), (7, 4), (7, 6), (7, 3),
        (7, 7), (7, 2), (7, 8), (7, 1), (7, 9)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print final status and exit
    print(f"Status: {game.status().value}")
    return game


if __name__ == "__main__":
    run_demo()