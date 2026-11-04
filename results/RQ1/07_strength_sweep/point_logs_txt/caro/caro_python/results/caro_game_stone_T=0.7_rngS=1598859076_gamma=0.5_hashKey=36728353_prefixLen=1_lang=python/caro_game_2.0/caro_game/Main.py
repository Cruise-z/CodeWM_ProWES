"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win sequence.

    Returns:
        The terminal game state with X_WON status.
    """
    # Create game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact canonical nine-move sequence
    # Moves 1-8: X places stones horizontally
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 10),
        # Moves 6-8: O places stones horizontally to block
        (6, 6), (6, 7), (6, 8),
        # Move 9: X wins with horizontal line of 5
        (7, 5)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")