"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The game instance in its final state after the demo.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence for X
    # These positions form a horizontal line: (7,1) through (7,5) for X
    # Then (7,0) through (7,4) for O to block, but we'll play 9 moves to get X win
    # Let's define the 9 moves explicitly:
    # 1. (7, 0) - Player X
    # 2. (6, 0) - Player O 
    # 3. (7, 1) - Player X
    # 4. (6, 1) - Player O
    # 5. (7, 2) - Player X
    # 6. (6, 2) - Player O
    # 7. (7, 3) - Player X
    # 8. (6, 3) - Player O
    # 9. (7, 4) - Player X (win)
    
    moves: List[tuple[int, int]] = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X - this completes 5 in a row horizontally
    ]
    
    # Execute each move
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print a single status line
    print(f"Status: {final_game.status().value}")