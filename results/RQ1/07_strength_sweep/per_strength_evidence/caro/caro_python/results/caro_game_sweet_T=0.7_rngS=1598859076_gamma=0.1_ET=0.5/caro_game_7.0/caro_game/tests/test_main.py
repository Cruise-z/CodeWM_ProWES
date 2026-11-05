"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected outcome."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = run_demo()  # This leaves the game in X_WON状态
    
    # Attempting to move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Recreate a fresh game to test InvalidMoveError
    new_game = CaroGame()
    
    # Move out of bounds should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        new_game.move(-1, 0)
    
    # Move on occupied cell should raise InvalidMoveError
    new_game.move(0, 0)
    with pytest.raises(InvalidMoveError):
        new_game.move(0, 0)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Move positions: (row, col) forming a horizontal line 
    moves = [
        (7, 5),   # X
        (7, 6),   # O  
        (7, 7),   # X
        (7, 8),   # O
        (7, 9),   # X
        (7, 10),  # O
        (7, 11),  # X
        (7, 12),  # O
        (7, 13),  # X - This should win!
    ]
    
    # Play first 8 moves, expecting no win
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
    # Play ninth move, expecting win
    game.move(*moves[-1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify final history has all moves
    history = game.history()
    assert len(history) == 9
    for i, move in enumerate(history):
        expected_player = Player.X if i % 2 == 0 else Player.O
        assert move.player == expected_player
        assert move.row == moves[i][0]
        assert move.col == moves[i][1]


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = run_demo()  # Gets game in X_WON state
    
    # Reset the game
    game.reset()
    
    # Check that board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check that history is cleared
    assert len(game.history()) == 0
    
    # Check that status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Check that winner is None
    assert game.winner() is None
    
    # Check that current player is reset to first player (X)
    assert game.current_player() == Player.X