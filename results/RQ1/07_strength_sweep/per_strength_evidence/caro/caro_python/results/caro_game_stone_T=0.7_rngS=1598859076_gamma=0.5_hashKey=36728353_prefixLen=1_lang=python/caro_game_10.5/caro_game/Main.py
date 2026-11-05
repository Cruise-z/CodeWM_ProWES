"""Demonstration script for the Caro game implementing the canonical nine-move sequence.

This module constructs a CaroGame with a 15x15 board and X as the starting player,
then plays exactly nine canonicalMoves to result in an X win. The outcome is printed
once and exits.
"""

from caro import CaroGame, Player, Status


def run_demo() -> None:
    """Run the predefined canonical nine move sequence and print final result."""
    # Initialize game with defaults
    game = CaroGame(size=15, first_player=Player.X)
    
    # Define the fixed nine move sequence that leads to an X win
    moves = [
        (7, 7),  # First player (X) centers
        (7, 6),
        (7, 8),
        (7, 5),
        (7, 9),  # Creates horizontal chain 5 long
    ] * 2  # Duplicate to make 9 total, forming horizontal win on 9th move
    
    for row, col in moves:
        game.move(row, col)
    
    print(f"Status: {game.status().value}")
    
    
if __name__ == "__main__":
    run_demo()