"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal X win on the ninth move:
    1. X places at (7, 0) - first move
    2. O places at (7, 1) - second move
    3. X places at (7, 2) - third move
    4. O places at (7, 3) - fourth move
    5. X places at (7, 4) - fifth move
    6. O places at (7, 5) - sixth move
    7. X places at (7, 6) - seventh move
    8. O places at (7, 7) - eighth move
    9. X places at (7, 8) - ninth move (wins horizontally)

    Returns:
        The finalized game instance after the nine moves have been executed.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute canonical moves: horizontal X win on ninth move
    canonical_moves = [
        (7, 0),  # X
        (7, 1),  # O  
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X - wins!
    ]
    
    for row, col in canonical_moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")