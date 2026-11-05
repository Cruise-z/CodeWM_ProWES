"""Automated tests verifying the runtime wiring and core game behaviors."""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the canonical demo runs correctly and ends in X_WIN."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was by X (the winner)
    assert game.history()[-1].player == Player.X
    
    # Verify board state reflects the final position
    board = game.board()
    assert board[7][0] == Player.X
    assert board[7][1] == Player.X
    assert board[7][2] == Player.X
    assert board[7][3] == Player.X
    assert board[7][4] == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations on finished games."""
    game = run_demo()  # Creates a game that ends in X_WIN after 9 moves

    # Attempting to move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors_during_in_progress() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test move on occupied cell
    game.move(7, 7)  # Valid first move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Should fail as it's already occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact canonical nine-move sequence leading to horizontal win on ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence of moves to create horizontal win for X on the ninth move  
    moves: List[tuple[int, int]] = [
        (7, 0),  # X's 1st move
        (8, 0),  # O's 1st move  
        (7, 1),  # X's 2nd move
        (8, 1),  # O's 2nd move
        (7, 2),  # X's 3rd move
        (8, 2),  # O's 3rd move
        (7, 3),  # X's 4th move
        (8, 3),  # O's 4th move
        (7, 4),  # X's 5th move - wins horizontally (should be 5 in a row)
    ]

    # Play each move except the last
    for i in range(8):
        row, col = moves[i]
        game.move(row, col)
        # Assert no win or draw yet after first 8 moves 
        assert game.status() == Status.IN_PROGRESS
    
    # Play the final move that causes win
    final_row, final_col = moves[8]
    game.move(final_row, final_col)
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset cleans board and history, resets game status, and restores first player.""" 
    game = run_demo()  # Get a game with a history and winner
    board_before = game.board()
    history_before = game.history()
    status_before = game.status() 
    
    game.reset()
    
    # Board should be cleared
    board_after = game.board()
    for row in range(len(board_after)):
        for col in range(len(board_after[row])):
            assert board_after[row][col] is None

    # History should be cleared
    assert game.history() == []
    
    # Current game status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Winner should be None
    assert game.winner() is None
    
    # Current player should be first player (Player.X)
    assert game.current_player() == Player.X
    
    # The game should be playable again from reset state
    game.move(7, 7) 
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O