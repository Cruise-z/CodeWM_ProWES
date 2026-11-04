"""Protocol-level pytest verifying runtime wiring and core rules."""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that Main.run_demo() returns a terminal game with X win after nine moves."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    # Verify the last move was at (0, 8)
    last_move = game.history()[-1]
    assert last_move.row == 0
    assert last_move.col == 8
    assert last_move.player == Player.X


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation."""
    game = CaroGame()
    # Complete the game with a win
    moves = [(0, i) for i in range(9)]
    for row, col in moves:
        game.move(row, col)
    # Attempting another move should raise GameOverError before checking bounds or occupation
    with pytest.raises(GameOverError):
        game.move(0, 9)


def test_validation_precedence_invalid_move_error_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on an IN_PROGRESS game."""
    game = CaroGame()
    # Attempting to move outside the board should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_validation_precedence_invalid_move_error_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cells on an IN_PROGRESS game."""
    game = CaroGame()
    # Occupy a cell
    game.move(0, 0)
    # Attempting to move to the same cell should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Play the first eight moves (no win)
    for i in range(8):
        game.move(0, i)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Ninth move should result in a win for X
    game.move(0, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play a few moves
    game.move(0, 0)
    game.move(0, 1)
    
    # Reset the game
    game.reset()
    
    # Verify the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify the history is cleared
    assert len(game.history()) == 0
    
    # Verify the status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify the winner is None
    assert game.winner() is None
    
    # Verify the current player is the first player
    assert game.current_player() == Player.X