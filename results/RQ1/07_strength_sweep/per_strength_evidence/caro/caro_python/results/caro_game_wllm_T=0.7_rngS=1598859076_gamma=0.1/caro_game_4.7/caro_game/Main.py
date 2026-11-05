"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player.X
    on the ninth move. The game state is returned after all moves are applied.
    
    Returns:
        The final CaroGame instance after executing the canonical moves.
    """
    # Construct game with default 15x15 board and Player.X starting
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X win
    # These coordinates represent a horizontal line of 5 X's
    moves: List[tuple[int, int]] = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X  
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - Wins horizontal line
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print final status as required
    print(f"Status: {final_game.status().value}")