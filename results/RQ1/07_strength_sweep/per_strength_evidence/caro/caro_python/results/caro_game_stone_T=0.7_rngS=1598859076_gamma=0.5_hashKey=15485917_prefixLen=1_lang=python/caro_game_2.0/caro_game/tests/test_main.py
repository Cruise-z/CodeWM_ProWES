"""Automated tests for the Caro game runtime and core behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify all moves were made by Player.X
    for move in game.history():
        assert move.player == Player.X
    
    # Verify the board shows a horizontal line of 9 X's at top row
    board_state = game.board()
    for col in range(9):
        assert board_state[0][col] == Player.X
    # Ensure the rest of the board is empty
    for row in range(15):
        for col in range(15):
            if row != 0 or col >= 9:
                assert board_state[row][col] is None


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in a win for X
    
    # Attempt to make another move after game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(1, 1)
    
    # Game state should remain unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""
    game = CaroGame()
    
    # Try moving out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Game state should remain unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS game."""
    game = CaroGame()
    
    # Make first move
    game.move(0, 0)
    
    # Try to move to the same position
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
    
    # Game state should remain unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Execute first 8 moves - no win should occur
    for i in range(8):
        game.move(0, i)
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
    
    # Ninth move should create a win for X
    game.move(0, 8)
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X
    
    # Verify all 9 moves were made by Player.X
    for i, move in enumerate(game.history()):
        assert move.row == 0
        assert move.col == i
        assert move.player == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to initial clean state."""
    # Start with canonical game
    original_game = run_demo()
    
    # Reset the game
    original_game.reset()
    
    # After reset, game should be in initial state
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert len(original_game.history()) == 0
    assert original_game.current_player() == Player.X
    
    # Board should be completely empty
    board_state = original_game.board()
    for row in range(15):
        for col in range(15):
            assert board_state[row][col] is None