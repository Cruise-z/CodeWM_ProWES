"""Automated tests for the Caro game implementation.

This module verifies the core functionality of the Caro game including:
- Runtime wiring and demo execution
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior
- Error paths
"""

import pytest

from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected result."""
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert final_game.history()[-1].player == Player.X
    
    # Verify the board reflects the final state
    board_state = final_game.board()
    expected_last_move = (7, 11)  # The ninth move that caused the win
    assert board_state[expected_last_move[0]][expected_last_move[1]] == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Make moves to reach a win state
    moves_to_win = [
        (7, 7),  # X
        (7, 6),  # O
        (7, 8),  # X
        (7, 5),  # O
        (7, 9),  # X
        (7, 4),  # O
        (7, 10), # X
        (7, 3),  # O
        (7, 11), # X - should win
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Test that InvalidMoveError is properly raised for out-of-bounds moves even after game over
    with pytest.raises(GameOverError):
        game.move(-1, 0)
    
    # Test that InvalidMoveError is properly raised for occupied cells even after game over
    with pytest.raises(GameOverError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # These moves should lead to X winning on the ninth move
    moves = [
        (7, 7),  # X - 1st move
        (7, 6),  # O - 2nd move
        (7, 8),  # X - 3rd move
        (7, 5),  # O - 4th move
        (7, 9),  # X - 5th move
        (7, 4),  # O - 6th move
        (7, 10), # X - 7th move
        (7, 3),  # O - 8th move
        (7, 11), # X - 9th move, should win
    ]
    
    # Execute moves and verify intermediate states
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check that game is still in progress until the 9th move
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        else:
            # On the 9th move, game should be won by X
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
            
            # Verify the winning move was recorded
            assert game.history()[-1].row == row
            assert game.history()[-1].col == col
            assert game.history()[-1].player == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Make some moves to change the game state
    moves = [(7, 7), (7, 6), (7, 8)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify we have a non-empty history and game isn't in progress
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # O's turn after X's move
    
    # Reset the game
    game.reset()
    
    # Verify everything is reset correctly
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Should be back to first player
    assert game.winner() is None
    assert game.board() == [[None] * 15 for _ in range(15)]  # Empty board


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for invalid moves during IN_PROGRESS games."""
    game = CaroGame(size=15, first_player=Player.X)
    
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
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to move on occupied cell
    
    # Test that no state changes occurred due to invalid moves
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Should be O's turn


def test_game_over_error_raised_when_game_finished():
    """Test that GameOverError is raised for any move attempt after the game ends."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play until game ends (X wins)
    moves = [
        (7, 7),  # X
        (7, 6),  # O
        (7, 8),  # X
        (7, 5),  # O
        (7, 9),  # X
        (7, 4),  # O
        (7, 10), # X
        (7, 3),  # O
        (7, 11), # X - win
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Now game should be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Ensure state remains unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9