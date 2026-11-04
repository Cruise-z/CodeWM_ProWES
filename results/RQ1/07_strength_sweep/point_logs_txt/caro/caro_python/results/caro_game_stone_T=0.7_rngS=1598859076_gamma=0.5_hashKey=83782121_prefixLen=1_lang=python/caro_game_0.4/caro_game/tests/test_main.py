"""Automated tests for the Caro game main module and core functionality."""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the demo and capture the final game state
    final_game = run_demo()
    
    # Verify the game is in the expected final state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 10


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame()
    
    # Make moves to reach a win condition
    moves_to_win = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10), # X - Win
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
    
    # After game ends, any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Game should still be in X_WON state
    assert game.status() == Status.X_WON
    
    # Test InvalidMoveError for out-of-bounds move
    game.reset()
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test InvalidMoveError for occupied cell
    game.reset()
    game.move(0, 0)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to overwrite


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win scenario."""
    game = CaroGame()
    
    # Make first 8 moves without winning
    moves_before_win = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
    ]
    
    for row, col in moves_before_win:
        game.move(row, col)
        
    # Game should still be in progress
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # Make the ninth move that creates a horizontal win for X
    game.move(7, 10)  # X at (7,10)
    
    # Verify win condition
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history length
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.O)
    
    # Make some moves
    moves = [
        (0, 0),
        (0, 1),
        (1, 0),
        (1, 1),
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is in progress
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # O started, so X should be current
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Should be back to first player
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None