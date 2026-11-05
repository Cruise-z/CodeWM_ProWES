"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to produce a horizontal win for Player X on the ninth move.
    Moves are:
    1. (7, 6) - X
    2. (7, 7) - O  
    3. (7, 5) - X
    4. (7, 8) - O
    5. (7, 4) - X
    6. (7, 9) - O
    7. (7, 3) - X
    8. (7, 10) - O
    9. (7, 2) - X (wins)
    
    Returns:
        The final CaroGame instance after executing all nine moves.
    """
    # Initialize game with default settings
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2)   # X - wins
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")