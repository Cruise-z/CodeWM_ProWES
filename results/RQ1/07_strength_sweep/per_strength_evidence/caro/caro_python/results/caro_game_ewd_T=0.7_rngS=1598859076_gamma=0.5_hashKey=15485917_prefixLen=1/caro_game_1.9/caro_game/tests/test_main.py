"""Automated tests for the Caro game runtime and core rules."""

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
    
    # Verify the last move was made by Player.X
    assert game.history()[-1].player == Player.X
    
    # Verify the board shows a win for X
    board_state = game.board()
    # Check that the winning position is indeed occupied by X
    winning_row, winning_col = 7, 2
    assert board_state[winning_row][winning_col] == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in a win for X
    
    # Attempting to make another move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""
    game = CaroGame()
    
    # Try to move outside the board boundaries
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Beyond board size
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond board size


def test_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS game."""
    game = CaroGame()
    
    # Make a first move to occupy a cell
    game.move(7, 7)
    
    # Try to move to the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Sequence that leads to a horizontal win for X on the ninth move
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - Should win here
    ]
    
    # Play first 8 moves, verify no win yet
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # Ensure game is still in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Play the ninth move that should cause a win
    game.move(*moves[-1])
    
    # Check win condition
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Perform some moves
    game.move(7, 7)
    game.move(6, 6)
    
    # Verify game is not in initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify everything is reset
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None