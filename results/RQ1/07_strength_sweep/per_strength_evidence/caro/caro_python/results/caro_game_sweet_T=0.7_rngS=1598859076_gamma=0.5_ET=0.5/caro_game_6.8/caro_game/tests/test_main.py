"""Automated tests for the Caro game runtime and core logic."""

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
    
    # Verify the last move was at (7, 5) by X
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 5
    assert last_move.player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This results in X_WON after 9 moves
    
    # Attempting to move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells 
    during an IN_PROGRESS game.
    """
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell move
    game.move(0, 0)  # Make a valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move to same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence:
    - No win before ninth move
    - Immediate win on ninth move
    """
    game = CaroGame()
    
    # Sequence that results in a horizontal win for X on the ninth move
    canonical_moves = [
        (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
        (6, 0), (6, 1), (6, 2), (7, 5)
    ]
    
    # Play first 8 moves, should be IN_PROGRESS
    for i, (row, col) in enumerate(canonical_moves[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Play ninth move, should result in X_WON
    game.move(*canonical_moves[-1])  # Last move
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Make some moves
    game.move(0, 0)
    game.move(1, 1)
    
    # Verify state change
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify state restoration
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None