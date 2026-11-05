"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence places X pieces horizontally at positions (7,0) through (7,8),
    resulting in an X win on the ninth move.
    
    Returns:
        The game state after nine moves.
    """
    # Construct game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence
    # Moves are chosen to create a horizontal win for X on the ninth move
    canonical_moves = [
        (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
        (6, 0), (6, 1), (6, 2), (7, 5)
    ]
    
    for row, col in canonical_moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")