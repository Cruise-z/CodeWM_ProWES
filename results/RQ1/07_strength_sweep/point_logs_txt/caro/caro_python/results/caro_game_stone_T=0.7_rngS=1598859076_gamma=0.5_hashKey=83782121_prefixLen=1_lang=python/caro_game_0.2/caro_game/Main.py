"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal line of five X's starting at (7, 0),
    then places O's to block and create a winning condition for X on the ninth move.
    This demonstrates the game's core mechanics: validation, turn management, and win detection.

    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Construct game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence:
    # 1. X at (7, 0) - First move
    game.move(7, 0)
    
    # 2. O at (7, 2) - Block horizontal
    game.move(7, 2)
    
    # 3. X at (7, 1) - Continue horizontal
    game.move(7, 1)
    
    # 4. O at (7, 4) - Block horizontal
    game.move(7, 4)
    
    # 5. X at (7, 3) - Continue horizontal
    game.move(7, 3)
    
    # 6. O at (7, 6) - Block horizontal
    game.move(7, 6)
    
    # 7. X at (7, 5) - Continue horizontal
    game.move(7, 5)
    
    # 8. O at (7, 8) - Block horizontal
    game.move(7, 8)
    
    # 9. X at (7, 7) - Complete five-in-a-row horizontally to win
    game.move(7, 7)
    
    return game


if __name__ == "__main__":
    # Execute the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")