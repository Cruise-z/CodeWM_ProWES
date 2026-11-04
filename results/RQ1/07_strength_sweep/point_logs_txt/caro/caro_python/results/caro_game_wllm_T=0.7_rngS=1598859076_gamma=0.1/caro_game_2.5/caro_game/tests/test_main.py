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
    
    # Verify the history has exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by Player X
    assert game.history()[-1].player == Player.X
    
    # Verify the board state reflects the final move
    board_state = game.board()
    assert board_state[7][11] == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame()
    
    # First, make some moves to progress the game
    game.move(7, 3)
    game.move(7, 4)
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 9)
    game.move(7, 10)
    
    # Now the game should be won by X
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 11)
    
    # Even out-of-bounds moves after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(20, 20)
    
    # And occupied moves should also raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 3)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence results in a horizontal win on ninth move."""
    game = CaroGame()
    
    # These are the exact moves from the canonical sequence
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - this should win
    ]
    
    # Play through the first 8 moves, should be IN_PROGRESS
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # After 8 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Now play the winning move
    game.move(7, 11)
    
    # Should now be X_WON
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Make some moves
    game.move(7, 3)
    game.move(7, 4)
    game.move(7, 5)
    
    # Verify game isn't in initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Game should now be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_different_first_player() -> None:
    """Test that the game works correctly with O as the first player."""
    game = CaroGame(first_player=Player.O)
    
    # Make moves in the canonical sequence but with O starting
    moves = [
        (7, 3),  # O first
        (7, 4),  # X second
        (7, 5),  # O third
        (7, 6),  # X fourth
        (7, 7),  # O fifth
        (7, 8),  # X sixth
        (7, 9),  # O seventh
        (7, 10), # X eighth
        (7, 11), # O ninth - this should win
    ]
    
    # Play through the first 8 moves, should be IN_PROGRESS
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Now play the winning move
    game.move(7, 11)
    
    # Should now be O_WON
    assert game.status() == Status.O_WON
    assert game.winner() == Player.O