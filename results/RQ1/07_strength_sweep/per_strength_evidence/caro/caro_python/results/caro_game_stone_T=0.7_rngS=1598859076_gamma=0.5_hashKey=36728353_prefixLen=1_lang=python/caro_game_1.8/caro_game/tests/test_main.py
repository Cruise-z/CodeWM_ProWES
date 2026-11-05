"""Protocol-level pytest verifying runtime wiring and core rules."""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that Main.run_demo() returns a terminal game with X win after nine moves."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before any other checks."""
    game = CaroGame()
    
    # Make moves to reach a win condition
    game.move(7, 3)
    game.move(7, 4)
    game.move(7, 2)
    game.move(7, 5)
    game.move(7, 1)
    game.move(7, 6)
    game.move(7, 0)
    game.move(7, 7)
    game.move(7, 8)  # This move should trigger a win for X
    
    # Verify the game is now in progress (it was just won)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth."""
    game = CaroGame()
    
    # First eight moves should not result in a win
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 2),  # X
        (7, 5),  # O
        (7, 1),  # X
        (7, 6),  # O
        (7, 0),  # X
        (7, 7),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Ninth move should result in win
    game.move(7, 8)  # X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test reset behavior: empty board, cleared history/winner, status IN_PROGRESS, first player restored."""
    game = CaroGame(first_player=Player.O)
    
    # Make some moves to change the state
    game.move(7, 3)
    game.move(7, 4)
    
    # Verify the game is in progress and has a history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # After reset, the board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # History should be empty
    assert len(game.history()) == 0
    
    # Winner should be None
    assert game.winner() is None
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should be restored to first player
    assert game.current_player() == Player.O