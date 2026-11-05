"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win sequence.

    Returns:
        The final game state after nine moves.
    """
    # Create a new game with default settings
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact canonical nine-move sequence
    # Moves 1-8: X places stones horizontally
    for col in range(8):
        game.move(7, col)  # Row 7, columns 0-7
    
    # Move 9: O places stone to block X's win, then X wins horizontally
    game.move(7, 8)  # O blocks at column 8
    game.move(7, 9)  # X wins at column 9
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")