"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

# Canonical nine-move sequence for horizontal X win
CANONICAL_MOVES = [
    (7, 7),  # X first
    (7, 6),  # O second
    (7, 8),  # X third
    (7, 5),  # O fourth
    (7, 9),  # X fifth
    (7, 4),  # O sixth
    (7, 10), # X seventh
    (7, 3),  # O eighth
    (7, 11), # X ninth - wins
]

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Construct game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact canonical sequence
    for row, col in CANONICAL_MOVES:
        game.move(row, col)
    
    return game

if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")