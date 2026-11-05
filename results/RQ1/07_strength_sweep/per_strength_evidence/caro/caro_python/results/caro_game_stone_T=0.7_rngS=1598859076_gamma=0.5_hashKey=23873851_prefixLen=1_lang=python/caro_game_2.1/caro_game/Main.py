"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win sequence.
    
    Returns:
        The final game state after executing the demo.
    """
    # Create game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move horizontal win sequence
    # Positions: (row, col) for X moves
    x_moves = [
        (7, 3), (7, 4), (7, 5), (7, 6), (7, 7),
        (6, 3), (8, 3), (5, 3), (9, 3)
    ]
    
    # Execute moves
    for row, col in x_moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")