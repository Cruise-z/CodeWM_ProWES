"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win demonstration.
    
    Returns:
        The terminal CaroGame instance with X_WON status after exactly nine moves.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact canonical nine-move sequence
    # Horizontal win for X on the ninth move
    moves = [
        (7, 3),  # Player X
        (8, 3),  # Player O
        (7, 4),  # Player X
        (8, 4),  # Player O
        (7, 5),  # Player X
        (8, 5),  # Player O
        (7, 6),  # Player X
        (8, 6),  # Player O
        (7, 7),  # Player X - wins here
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")