"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify final player is X (since X started and won)
    assert game.current_player() == Player.X
    
    # Verify winner is X
    assert game.winner() == Player.X
    
    # Verify 9 moves have been made
    assert len(game.history()) == 9


def test_validation_precedence() -> None:
    """Test that validation precedence is correctly implemented."""
    game = CaroGame()
    
    # First, make some valid moves to progress the game
    game.move(7, 3)  # X
    game.move(7, 4)  # O
    
    # At this point, game should be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Try to make another move - should work
    game.move(7, 5)  # X
    assert game.status() == Status.IN_PROGRESS
    
    # Now win the game
    game.move(7, 6)  # O
    game.move(7, 7)  # X
    game.move(7, 8)  # O
    game.move(7, 9)  # X
    game.move(7, 10)  # O
    game.move(7, 11)  # X - wins
    
    # Game is now over
    assert game.status() == Status.X_WON
    
    # Any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 12)
    
    # Invalid moves on a finished game also should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)  # Invalid because game is over


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is correctly raised for invalid moves during IN_PROGRESS games."""
    game = CaroGame()
    
    # Invalid: move out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid col
    
    # Invalid: move to occupied cell (even within bounds)
    game.move(7, 7)  # X
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Occupied cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence that results in a horizontal win for X."""
    # Construct new game for isolated testing
    game = CaroGame()
    
    # Move sequence that leads to horizontal 5-in-a-row for X
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X  
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - Should win horizontally
    ]
    
    # Play through until 8th move inclusive
    for i, (row, col) in enumerate(moves[:-1]):  # Skip last move to check no premature win
        game.move(row, col)
        # Verify no win yet
        assert game.status() == Status.IN_PROGRESS
    
    # Play last move to trigger win
    game.move(7, 11)  # X
    # Should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain all 9 moves
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test reset restores clean initial state.""" 
    game = CaroGame()
    
    # Make several moves to get a non-trivial state
    game.move(7, 3)  # X
    game.move(7, 4)  # O
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    
    # Reset the game
    game.reset()
    
    # Board should now be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Reset should clear history
    assert len(game.history()) == 0
    
    # Reset should clear winner
    assert game.winner() is None
    
    # Reset should restore initial status
    assert game.status() == Status.IN_PROGRESS
    
    # Reset should restore initial first player
    assert game.current_player() == Player.X
    
    # Reset the game again with a different first player
    game2 = CaroGame(first_player=Player.O)
    game2.move(7, 3)  # O
    game2.reset()
    
    # Reset should restore initial status
    assert game2.status() == Status.IN_PROGRESS
    
    # Reset should restore initial first player for this game too
    assert game2.current_player() == Player.O