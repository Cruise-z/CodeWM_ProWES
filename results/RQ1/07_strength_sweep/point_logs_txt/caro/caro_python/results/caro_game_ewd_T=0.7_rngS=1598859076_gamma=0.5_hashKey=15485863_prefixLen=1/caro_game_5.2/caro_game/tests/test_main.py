"""Automated tests verifying the runtime wiring and core game behaviors."""

import pytest
from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win():
    """Test that the canonical demo runs correctly and results in X_WIN."""
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was by Player.X at (7, 11)
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 11


def test_validation_precedence():
    """Test that GameOverError is raised before other validations on finished games."""
    game = run_demo()  # Creates a game ending in X_WIN
    
    # Attempting a move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out of bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Test out of bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of upper bound row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of upper bound column
    
    # Test move on occupied cell
    game.move(7, 7)  # Valid first move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Same position again


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence leads to horizontal win on ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves, checking for no win
    moves = [
        (7, 7),  # X plays at center
        (7, 6),  # O plays left of center
        (7, 8),  # X plays right of center
        (7, 5),  # O plays further left 
        (7, 9),  # X plays further right
        (7, 4),  # O plays even further left
        (7, 10), # X plays even further right
        (7, 3),  # O plays further left again
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Should not have a winner before the ninth move
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        # History should grow with each move
        assert len(game.history()) == i + 1
    
    # Make the ninth and final move that causes win
    game.move(7, 11)  # X plays one spot further right to win
    
    # Now should be in X_WON status
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores the game to pristine state."""
    game = run_demo()  # Start with a game ending in X_WIN
    
    # Reset the game
    game.reset()
    
    # Board should be empty
    board_snapshot = game.board()
    for row in range(len(board_snapshot)):
        for col in range(len(board_snapshot[0])):
            assert board_snapshot[row][col] is None

    # History should be cleared
    assert game.history() == []
    
    # Winner should be None
    assert game.winner() is None
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should be first player (Player.X)
    assert game.current_player() == Player.X
    
    # The game should be playable again from the start state
    game.move(7, 7)  # Should work fine now
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O