"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to create a horizontal win for Player X on the ninth move.
    This function performs exactly nine moves:
    1. X at (7, 3)
    2. O at (7, 4)
    3. X at (7, 5)
    4. O at (7, 6)
    5. X at (7, 7)
    6. O at (7, 8)
    7. X at (7, 9)
    8. O at (7, 10)
    9. X at (7, 11) - wins horizontally

    Returns:
        The final state of the CaroGame after executing the sequence.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    moves = [
        (7, 3), (7, 4), (7, 5), (7, 6),
        (7, 7), (7, 8), (7, 9), (7, 10), (7, 11)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")