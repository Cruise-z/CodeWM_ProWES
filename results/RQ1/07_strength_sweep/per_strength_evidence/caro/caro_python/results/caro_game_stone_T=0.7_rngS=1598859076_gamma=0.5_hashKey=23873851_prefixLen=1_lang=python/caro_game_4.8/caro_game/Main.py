"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The final game state after the demo completes.
    """
    # Initialize game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal X win pattern
    # Positions: (row, col) for X moves
    x_moves: List[tuple[int, int]] = [
        (7, 3), (7, 4), (7, 5), (7, 6), (7, 7),  # 5 in a row
        (6, 3), (8, 3), (6, 7), (8, 7)           # Complete 5 in a row horizontally
    ]
    
    # Execute moves
    for row, col in x_moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get final state
    final_game = run_demo()
    
    # Print single status line as required
    print(f"Status: {final_game.status().value}")