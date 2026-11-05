"""Runtime bootstrap for the Caro game canonical demonstration."""

from typing import Any

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    This function performs the exact sequence of moves needed to demonstrate
    a horizontal win for Player X. The sequence is hardcoded to ensure
    deterministic behavior and reproducible results for testing.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Initialize the game with default settings (15x15 board, X starts)
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal win:
    # X places at (7, 0) through (7, 4) to form a horizontal line
    # Then O blocks at (7, 5) to prevent immediate win for X
    # X then places at (7, 6) to complete the winning line
    
    # 1st move: X at (7, 0)
    game.move(7, 0)
    # 2nd move: O at (7, 1)
    game.move(7, 1)
    # 3rd move: X at (7, 2)
    game.move(7, 2)
    # 4th move: O at (7, 3)
    game.move(7, 3)
    # 5th move: X at (7, 4)
    game.move(7, 4)
    # 6th move: O at (7, 5)
    game.move(7, 5)
    # 7th move: X at (7, 6)
    game.move(7, 6)
    # 8th move: O at (7, 7)
    game.move(7, 7)
    # 9th move: X at (7, 8) - completes horizontal win for X
    game.move(7, 8)
    
    # Verify game ended in X_WIN after these moves
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    return game


if __name__ == "__main__":
    # Execute the canonical demonstration
    final_game = run_demo()
    
    # Print final status as required
    print(f"Status: {final_game.status().value}")