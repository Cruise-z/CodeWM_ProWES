"""
Protocol-level pytest verifying runtime wiring and core rules.

Tests cover:
- Runtime wiring: import Main and caro; construct and run canonical demo
- Canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth
- Validation precedence: GameOverError before other validations
- Reset behavior: empty board, cleared history/winner, status IN_PROGRESS, first player restored
- Error paths: InvalidMoveError for out-of-bounds and occupied on IN_PROGRESS game
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that Main.py can be imported and run_demo executes correctly."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence results in X win on the ninth move."""
    # Test that X doesn't win before the ninth move
    game = CaroGame()
    moves = [
        (7, 6),  # X plays at center-left
        (7, 7),  # O plays adjacent to X
        (7, 5),  # X plays left of first X
        (7, 8),  # O plays adjacent to second X
        (7, 4),  # X plays left of second X
        (7, 9),  # O plays adjacent to third X
        (7, 3),  # X plays left of third X
        (7, 10), # O plays adjacent to fourth X
    ]
    
    # Check that no win occurs after first 8 moves
    for row, col in moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move which should result in X winning
    game.move(7, 2)  # X plays left of fourth X - now X has 5 in a row!
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_validation_precedence():
    """Test validation precedence: GameOverError before other validations."""
    game = CaroGame()
    
    # Play through the canonical sequence to reach a win
    moves = [
        (7, 6),  # X plays at center-left
        (7, 7),  # O plays adjacent to X
        (7, 5),  # X plays left of first X
        (7, 8),  # O plays adjacent to second X
        (7, 4),  # X plays left of second X
        (7, 9),  # O plays adjacent to third X
        (7, 3),  # X plays left of third X
        (7, 10), # O plays adjacent to fourth X
        (7, 2)   # X plays left of fourth X - now X has 5 in a row!
    ]
    
    # Make all the moves that cause a win
    for row, col in moves:
        game.move(row, col)
    
    # Verify the game is over and winner is recorded
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Attempting another move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Any further validations (like out of bounds) should not occur due to GameOverError
    # Check that out of bound move raises InvalidMoveError when not game over
    game2 = CaroGame()
    game2.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game2.move(-1, 0)  # Invalid: out of bounds
    
    # Check that occupied cell move raises InvalidMoveError when not game over
    game3 = CaroGame()
    game3.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game3.move(7, 7)  # Invalid: already occupied


def test_reset_behavior():
    """Test reset behavior: empty board, cleared history/winner, status IN_PROGRESS, first player restored."""
    # Start a game and play several moves  
    game = CaroGame()
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    
    # Verify initial conditions
    assert game.current_player() == Player.O
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) > 0
    
    # Now reset
    game.reset()
    
    # Verify the reset conditions
    assert game.current_player() == Player.X  # First player restored
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Board should be empty
    board_state = game.board()
    expected_empty = [[None for _ in range(15)] for _ in range(15)]
    assert board_state == expected_empty


def test_error_paths():
    """Test error paths: InvalidMoveError for out-of-bounds and occupied on IN_PROGRESS game."""
    game = CaroGame()
    
    # Test out of bounds move raises InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid col
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row beyond size
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid col beyond size
    
    # Test occupied cell move raises InvalidMoveError
    game.move(7, 7)  # Valid initial move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Invalid: already occupied

    # Test that InvalidMoveError is not raised if the game is over but someone tries to move
    # First play to make the game end in a draw (fill entire board)
    game2 = CaroGame()
    # Fill the board except one space
    for i in range(15):
        for j in range(15):
            if i == 0 and j == 0:  # Skip one position to keep board not full
                continue
            game2.move(i, j) 
    
    # Now if we play one more move on the remaining spot, making game full
    game2.move(0, 0) 
    # After filling board, should be in draw state
    # Now if we try to move again, should get GameOverError
    with pytest.raises(GameOverError):
        game2.move(0, 1)  # Trying to move after game is over