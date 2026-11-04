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
    
    # Verify current player is still Player.X (since game ended)
    assert game.current_player() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in X_WON
    
    # Attempting to make a move after game ends should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Try moving out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Make first move
    game.move(7, 7)
    
    # Try to make a move on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Start fresh game
    game = CaroGame()
    
    # Sequence that leads to horizontal win for X on the ninth move
    moves = [
        (7, 6),  # X: row 7, col 6
        (6, 6),  # O: row 6, col 6
        (7, 7),  # X: row 7, col 7
        (6, 7),  # O: row 6, col 7
        (7, 8),  # X: row 7, col 8
        (6, 8),  # O: row 6, col 8
        (7, 9),  # X: row 7, col 9
        (6, 9),  # O: row 6, col 9
        (7, 10), # X: row 7, col 10 - completes 5 in a row horizontally
    ]
    
    # Play through all moves except the last
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        
        # Check that game is still in progress before the final move
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
        # Check that history reflects correct number of moves
        assert len(game.history()) == i + 1
    
    # Now make the winning move
    game.move(7, 10)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should have 9 moves total
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    # Start a game and play some moves
    game = CaroGame()
    
    # Play a few moves
    game.move(7, 7)
    game.move(6, 6)
    game.move(7, 8)
    
    # Verify we have moves in history and game isn't finished
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # After reset, board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # History should be cleared
    assert len(game.history()) == 0
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Winner should be None
    assert game.winner() is None
    
    # Current player should be first player (X)
    assert game.current_player() == Player.X
    
    # The board should be the original size
    assert len(board_state) == 15
    assert len(board_state[0]) == 15