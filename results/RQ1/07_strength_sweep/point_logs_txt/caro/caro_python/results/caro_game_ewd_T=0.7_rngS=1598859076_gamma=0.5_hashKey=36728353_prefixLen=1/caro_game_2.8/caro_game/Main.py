"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win sequence.

    Returns:
        The terminal game state with X_WON status.
    """
    # Create game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact nine-move canonical sequence
    # Moves: (0, 0) through (0, 8) for player X to achieve horizontal win
    moves = [(0, i) for i in range(9)]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify final state
    assert game.status() == Player.X_WON
    return game


if __name__ == "__main__":
    # Run the demo and print final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")