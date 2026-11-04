"""Automated tests verifying the runtime wiring and core game behaviors."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the runtime demo executes correctly and results in X win."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player X
    assert final_game.history()[-1].player == Player.X
    
    # Verify the board reflects the final state
    board = final_game.board()
    assert board[7][0] == Player.X
    assert board[7][1] == Player.X
    assert board[7][2] == Player.X
    assert board[7][3] == Player.X
    assert board[7][4] == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # Make moves to get to a win state
    game.move(7, 0)
    game.move(8, 0)
    game.move(7, 1)
    game.move(8, 1)
    game.move(7, 2)
    game.move(8, 2)
    game.move(7, 3)
    game.move(8, 3)
    game.move(7, 4)  # This should result in X win
    
    # Verify game is now in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError before any other checks
    with pytest.raises(GameOverError):
        game.move(7, 5)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move (negative index)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test out-of-bounds move (beyond board size)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test move on occupied cell
    game.move(7, 0)
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence results in horizontal win on ninth move."""
    game = CaroGame()
    
    # Sequence of moves leading to horizontal win for X on the ninth move
    moves = [
        (7, 0),  # X plays at (7, 0)
        (8, 0),  # O plays at (8, 0)
        (7, 1),  # X plays at (7, 1)
        (8, 1),  # O plays at (8, 1)
        (7, 2),  # X plays at (7, 2)
        (8, 2),  # O plays at (8, 2)
        (7, 3),  # X plays at (7, 3)
        (8, 3),  # O plays at (8, 3)
        (7, 4),  # X plays at (7, 4) - this should result in a win for X
    ]
    
    # Play first 8 moves, checking game remains in progress
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.current_player() == Player.O if i % 2 == 0 else Player.X
    
    # Play final move that causes win
    game.move(7, 4)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset method restores game to initial clean state."""
    game = CaroGame()
    
    # Make some moves to change the state
    game.move(7, 0)
    game.move(8, 0)
    game.move(7, 1)
    game.move(8, 1)
    game.move(7, 2)
    game.move(8, 2)
    game.move(7, 3)
    game.move(8, 3)
    game.move(7, 4)  # Results in X win
    
    # Reset the game
    game.reset()
    
    # Check that board is empty
    board = game.board()
    for row in range(len(board)):
        for col in range(len(board[row])):
            assert board[row][col] is None
    
    # Check that history is cleared
    assert game.history() == []
    
    # Check that status is back to IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Check that winner is None
    assert game.winner() is None
    
    # Check that current player is back to first player (X)
    assert game.current_player() == Player.X
    
    # Test that a new move can be made
    game.move(7, 0)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O