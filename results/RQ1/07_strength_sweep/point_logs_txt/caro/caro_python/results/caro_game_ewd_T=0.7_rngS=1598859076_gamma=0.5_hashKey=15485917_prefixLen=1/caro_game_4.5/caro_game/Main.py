"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The finalized game instance with X_WON status.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence
    # Move 1: X places at (7, 3)
    game.move(7, 3)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Move 2: O places at (7, 4)  
    game.move(7, 4)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Move 3: X places at (7, 5)
    game.move(7, 5)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Move 4: O places at (7, 6)
    game.move(7, 6)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Move 5: X places at (7, 7)
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Move 6: O places at (7, 0)
    game.move(7, 0)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Move 7: X places at (7, 1)
    game.move(7, 1)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Move 8: O places at (7, 2)
    game.move(7, 2)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Move 9: X places at (7, 8) - wins!
    game.move(7, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")