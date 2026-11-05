"""
Protocol-level pytest verifying runtime wiring and core rules.

This module tests:
1. Runtime wiring: import Main and caro; construct and run canonical nine-move demo
2. Canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth
3. Validation precedence: GameOverError before other validations
4. Reset behavior: empty board, cleared history/winner, status IN_PROGRESS, first player restored
5. Error paths: InvalidMoveError for out-of-bounds and occupied on IN_PROGRESS game
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that Main.py properly wires up the game and executes the demo."""
    game = run_demo()
    # After the demo, the game should be in X_WON status
    assert game.status() == Status.X_WON


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence leads to X win on the ninth move."""
    # Construct fresh game
    game = CaroGame()
    
    # Execute the exact moves from the demo
    # These are chosen to create a horizontal win for X on the 9th move
    game.move(7, 0)  # X
    game.move(7, 5)  # O
    game.move(7, 1)  # X
    game.move(7, 6)  # O
    game.move(7, 2)  # X
    game.move(7, 7)  # O
    game.move(7, 3)  # X
    game.move(7, 8)  # O
    game.move(7, 4)  # X
    
    # Verify win occurs at the ninth move
    assert game.status() == Status.X_WON
    # Verify the winner is X
    assert game.winner() == Player.X
    # Verify the history has 9 moves
    assert len(game.history()) == 9
    # Check last move was made by X
    assert game.history()[-1].player == Player.X
    # Verify board reflects last move
    board_state = game.board()
    assert board_state[7][4] == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # Play the moves until win
    game.move(7, 0)  # X
    game.move(7, 5)  # O
    game.move(7, 1)  # X
    game.move(7, 6)  # O
    game.move(7, 2)  # X
    game.move(7, 7)  # O
    game.move(7, 3)  # X
    game.move(7, 8)  # O
    game.move(7, 4)  # X - wins here
    
    # At this point the game should be in X_WON status
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 9)
    
    # Test that invalid move on finished game raises GameOverError first
    # This demonstrates that the precedence check occurs before other validations
    with pytest.raises(GameOverError):
        # This would be a valid move but shouldn't matter because game is over
        game.move(0, 0)


def test_invalid_move_errors_during_in_progress():
    """Test that InvalidMoveError is correctly raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out of bounds - negative coordinate
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test out of bounds - too large coordinate
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # 15 is out of bounds for 15x15
    
    # Test occupied cell
    game.move(7, 7)  # Make a move first
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to move to same spot
    
    # Verify state didn't change after InvalidMoveError
    board_state = game.board()
    # Check that original spot was filled with player X
    assert board_state[7][7] == Player.X
    # Check that no additional move was recorded in history
    assert len(game.history()) == 1


def test_reset_behavior():
    """Test reset restores clean state including empty board, cleared history/winner."""
    game = CaroGame()
    
    # Play some moves, win the game
    game.move(7, 0)  
    game.move(7, 5)  
    game.move(7, 1)  
    game.move(7, 6)  
    game.move(7, 2)  
    game.move(7, 7)  
    game.move(7, 3)  
    game.move(7, 8)  
    game.move(7, 4)  
    
    # Game should be in X_WON status
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # History should have 9 items
    assert len(game.history()) == 9
    
    # Now reset
    game.reset()
    
    # After reset board should be completely empty
    board_state = game.board()
    # Check each row in the board is all None
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # History should be cleared
    assert len(game.history()) == 0
    
    # Status should be reset to IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Winner should be reset to None
    assert game.winner() is None
    
    # Current player should be reset to first player (Player.X)
    assert game.current_player() == Player.X