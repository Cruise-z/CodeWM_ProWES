"""Runtime bootstrap executing the canonical nine-move demo and printing once.

This module serves as the entry point for running the canonical Caro game
demo sequence, which results in a horizontal win for player X after exactly
nine moves.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win sequence.

    Returns:
        The final CaroGame instance after executing the demo sequence.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical nine-move sequence that leads to a horizontal X win
    # Move sequence: (7,2), (6,2), (7,3), (6,3), (7,4), (6,4), (7,5), (6,5), (7,6)
    moves = [
        (7, 2), (6, 2),  # X, O
        (7, 3), (6, 3),  # X, O
        (7, 4), (6, 4),  # X, O
        (7, 5), (6, 5),  # X, O
        (7, 6),          # X (winning move)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final game status as a single line
    print(f"Status: {final_game.status().value}")