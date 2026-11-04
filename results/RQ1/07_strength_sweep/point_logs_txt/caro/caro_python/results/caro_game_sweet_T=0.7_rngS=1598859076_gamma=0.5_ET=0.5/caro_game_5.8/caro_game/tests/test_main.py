"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime bootstraps correctly and produces expected result."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has 9 moves in history
    assert len(final_game.history()) == 9
    
    # Verify the board reflects the moves
    board_state = final_game.board()
    # First row should have 9 X's
    for col in range(9):
        assert board_state[0][col] == Player.X
    
    # Verify no O's were placed
    for row in range(15):
        for col in range(15):
            if row == 0 and col < 9:
                continue  # These should be X
            assert board_state[row][col] is None, f"Unexpected piece at ({row}, {col})"


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations in IN_PROGRESS games."""
    game = CaroGame()
    
    # Play through until the game ends
    for col in range(9):
        game.move(0, col)
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    
    # Trying to move should raise GameOverError, not InvalidMoveError
    with pytest.raises(GameOverError):
        game.move(1, 1)
    
    # Reset the game
    game.reset()
    
    # Now in IN_PROGRESS, try making an invalid move
    # Move outside board should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Move outside board should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Move on an occupied cell should raise InvalidMoveError
    game.move(0, 0)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move on the same spot


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Play the first 8 moves, should not win
    for i in range(8):
        game.move(0, i)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Make the 9th move, should win
    game.move(0, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify the history
    expected_history = []
    for i in range(9):
        expected_history.append((0, i, Player.X))
    
    actual_history = [(m.row, m.col, m.player) for m in game.history()]
    assert actual_history == expected_history


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Play some moves
    game.move(0, 0)
    game.move(1, 1)
    
    # Game should have state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # After reset, should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player restored
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Board should be empty
    board_state = game.board()
    for row in range(15):
        for col in range(15):
            assert board_state[row][col] is None