"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status
from caro.errors import GameOverError


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The canonical sequence is designed to produce a horizontal win for X
    on the ninth move. This demonstrates core game mechanics including
    move validation, win detection, and state transition.
    
    Returns:
        CaroGame: The game object in its final state after nine moves.
        
    Raises:
        GameOverError: If any move is attempted after game completion.
    """
    # Construct a game with default 15x15 size and X starting
    game = CaroGame(first_player=Player.X)
    
    # Define canonical moves that result in X win on the ninth move
    # These are hardcoded coordinates for a horizontal win pattern
    canonical_moves: List[tuple[int, int]] = [
        (7, 0), (8, 0), (7, 1), (8, 1), (7, 2),
        (8, 2), (7, 3), (8, 3), (7, 4)
    ]
    
    # Apply each move in the canonical sequence
    for row, col in canonical_moves:
        game.move(row, col)
    
    # The game should be in X_WON status now
    assert game.status() == Status.X_WON, f"Expected X_WON, got {game.status()}"
    
    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")