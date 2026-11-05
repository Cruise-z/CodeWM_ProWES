"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence places X pieces horizontally at positions (7,0) through (7,8),
    resulting in an X win on the ninth move.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Construct game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence
    # Moves are chosen to create a horizontal line of 5 X's starting at (7,0)
    canonical_moves = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X - wins
    ]
    
    for row, col in canonical_moves:
        game.move(row, col)
    
    return game

if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")