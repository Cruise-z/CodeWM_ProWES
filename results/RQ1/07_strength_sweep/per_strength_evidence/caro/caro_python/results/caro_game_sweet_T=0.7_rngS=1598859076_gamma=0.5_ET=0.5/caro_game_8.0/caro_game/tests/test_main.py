"""Automated tests for the Caro game implementation, validating runtime wiring and core behaviors."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 4


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    # Setup: run demo to reach a won state
    game = run_demo()
    
    # Verify that attempting to move raises GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify that the game state didn't change due to the raised exception
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test InvalidMoveError is raised appropriately for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Assuming 15x15 board
    
    # Test occupied cell move
    game.move(0, 0)  # Make a valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move to the same occupied cell


def test_canonical_nine_move_horizontal_win():
    """Test the exact nine-move sequence that results in a horizontal win for X."""
    game = CaroGame()
    
    # Sequence that results in X winning horizontally at (7, 4)
    moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X - wins
    ]
    
    # Play through moves and confirm no win until the 9th
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # Make the 9th move which should result in win
    game.move(7, 4)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify the win position in history
    winning_move = game.history()[-1]
    assert winning_move.row == 7
    assert winning_move.col == 4
    assert winning_move.player == Player.X


def test_reset_behavior():
    """Test that reset properly restores the game to its initial state."""
    # First run a complete game
    original_game = run_demo()
    
    # Reset the game
    original_game.reset()
    
    # Verify board is empty
    board_state = original_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify game properties return to initial state
    assert original_game.current_player() == Player.X
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert len(original_game.history()) == 0
    
    # Verify that a new move at (0, 0) doesn't immediately cause an error
    try:
        original_game.move(0, 0)
        assert original_game.status() == Status.IN_PROGRESS
        assert len(original_game.history()) == 1
    except Exception:
        pytest.fail("Move after reset should be valid")