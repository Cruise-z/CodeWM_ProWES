"""Automated tests verifying the runtime wiring and core game behaviors."""

import pytest
from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win():
    """Test that the canonical demo runs correctly and ends in X_WIN."""
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was at (7, 3) by X
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 3
    assert last_move.player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # Should end in X_WON after 9 moves
    
    # Attempting to move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move (negative index)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test out-of-bounds move (beyond board limits)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test move on occupied cell
    game.move(7, 7)  # Make first move successfully
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to play again at same position


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence produces a horizontal win on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # The canonical moves to create horizontal win for X on ninth move (7,3)
    moves = [
        (7, 7),  # X - 1st move
        (7, 8),  # O - 2nd move  
        (7, 6),  # X - 3rd move
        (7, 9),  # O - 4th move
        (7, 5),  # X - 5th move
        (7, 10), # O - 6th move
        (7, 4),  # X - 7th move
        (7, 11), # O - 8th move
        (7, 3),  # X - 9th move (should win)
    ]
    
    # Play first 8 moves, verify no win
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Play final move that creates win
    game.move(*moves[8])
    
    # Final result: X should win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores the game to pristine initial state."""
    game = run_demo()  # Run canonical game to get it in X_WON state
    
    # Reset the game
    game.reset()
    
    # After reset, the board should be empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None
    
    # History should be cleared
    assert game.history() == []
    
    # Winner should be None
    assert game.winner() is None
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should be first player (X)
    assert game.current_player() == Player.X
    
    # Board size should be preserved
    assert len(board_snapshot) == 15  # Default board size
    assert len(board_snapshot[0]) == 15  # Default board size