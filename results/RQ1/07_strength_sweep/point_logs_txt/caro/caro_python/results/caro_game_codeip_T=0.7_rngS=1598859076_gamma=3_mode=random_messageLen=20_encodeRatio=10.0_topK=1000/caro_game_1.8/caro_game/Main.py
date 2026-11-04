"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win sequence.

    Returns:
        The final game state after nine moves.
    """
    # Create a new game with default settings
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact nine-move canonical sequence
    # Moves 1-8: X places stones horizontally
    # Move 9: X wins horizontally
    moves = [
        (7, 3),  # X plays at (7,3)
        (7, 4),  # O plays at (7,4)
        (7, 5),  # X plays at (7,5)
        (7, 6),  # O plays at (7,6)
        (7, 7),  # X plays at (7,7)
        (7, 8),  # O plays at (7,8)
        (7, 9),  # X plays at (7,9)
        (7, 10), # O plays at (7,10)
        (7, 11), # X plays at (7,11) - wins!
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")