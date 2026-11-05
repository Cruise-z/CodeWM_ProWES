"""Entry point for the Caro game demonstration.

This module demonstrates the canonical nine-move horizontal win scenario
by constructing a CaroGame and playing the exact sequence of moves.
It then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win demonstration.

    Returns:
        The finalized game instance after the nine moves.
    """
    # Initialize game with default 15x15 board and Player.X starting
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact canonical nine-move sequence
    # Horizontal winning move on the 9th move
    moves = [
        (7, 3),  # Player X
        (7, 4),  # Player O
        (7, 5),  # Player X
        (7, 6),  # Player O
        (7, 7),  # Player X
        (7, 8),  # Player O
        (7, 9),  # Player X
        (7, 10), # Player O
        (7, 11), # Player X - wins here
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    return game
    

if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")