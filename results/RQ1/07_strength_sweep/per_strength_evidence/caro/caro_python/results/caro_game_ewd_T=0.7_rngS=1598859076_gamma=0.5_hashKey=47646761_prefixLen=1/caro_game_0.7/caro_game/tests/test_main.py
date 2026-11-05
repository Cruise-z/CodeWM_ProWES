"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board reflects the moves
    board_state = final_game.board()
    for i in range(9):
        assert board_state[0][i] == Player.X


def test_validation_precedence() -> None:
    """Test that validation precedence is strictly enforced."""
    game = CaroGame()
    
    # First, make some valid moves to get to IN_PROGRESS state
    game.move(0, 0)
    game.move(1, 1)
    
    # Try to make another move - this should work
    game.move(2, 2)
    
    # Now try to make a move after game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(3, 3)
    
    # Reset the game to IN_PROGRESS
    game.reset()
    
    # Try to make an out-of-bounds move - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to make an occupied cell move - should raise InvalidMoveError
    game.move(0, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Make first eight moves - no win should occur
    for i in range(8):
        game.move(0, i)
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Make the ninth move - this should result in a win
    game.move(0, 8)
    
    # Check that game is now won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history has exactly 9 moves
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to initial clean state."""
    game = CaroGame()
    
    # Make several moves
    game.move(0, 0)
    game.move(1, 1)
    game.move(2, 2)
    
    # Verify game is in progress and has history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # After reset, game should be IN_PROGRESS again
    assert game.status() == Status.IN_PROGRESS
    
    # History should be empty
    assert len(game.history()) == 0
    
    # Winner should be None
    assert game.winner() is None
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Current player should be first player (X)
    assert game.current_player() == Player.X