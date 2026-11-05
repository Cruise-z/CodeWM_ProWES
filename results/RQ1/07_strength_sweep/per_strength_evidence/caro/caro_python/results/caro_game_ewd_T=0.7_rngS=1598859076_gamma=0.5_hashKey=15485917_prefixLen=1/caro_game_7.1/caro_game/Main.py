"""Entry point for the Caro game demonstration.

This module constructs a CaroGame with default parameters (15x15 board,
Player.X starting), executes the exact canonical nine-move sequence to
achieve a horizontal X win, prints the final status, and then exits.
"""

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal X win on the
    ninth move, as per design specifications and testing requirements.

    Returns:
        The finalized CaroGame instance after the nine moves have been executed.
    """
    # Initialize the game with default parameters
    game = CaroGame()
    
    # Execute the exact canonical moves:
    # 1. X places at (7, 3) - horizontal start of potential line (shouldn't win)
    game.move(7, 3)
    assert game.current_player() == Player.O

    # 2. O places at (8, 3) - adjacent vertical (shouldn't win)
    game.move(8, 3)  
    assert game.current_player() == Player.X

    # 3. X places at (7, 4) - extends the horizontal chain - still < 5
    game.move(7, 4)  
    assert game.current_player() == Player.O

    # 4. O places at (8, 4) - adjacent vertical (shouldn't win)
    game.move(8, 4)  
    assert game.current_player() == Player.X

    # 5. X places at (7, 5) - extends the horizontal chain - still < 5
    game.move(7, 5)  
    assert game.current_player() == Player.O

    # 6. O places at (8, 5) - adjacent vertical (shouldn't win)
    game.move(8, 5)  
    assert game.current_player() == Player.X

    # 7. X places at (7, 6) - extends the horizontal chain - still < 5
    game.move(7, 6)  
    assert game.current_player() == Player.O

    # 8. O places at (8, 6) - adjacent vertical (shouldn't win)
    game.move(8, 6)  
    assert game.current_player() == Player.X

    # 9. X places at (7, 7) - extends the horizontal chain to exactly five - wins!
    game.move(7, 7)
    assert game.status() == Status.X_WON
    
    return game
    

if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")