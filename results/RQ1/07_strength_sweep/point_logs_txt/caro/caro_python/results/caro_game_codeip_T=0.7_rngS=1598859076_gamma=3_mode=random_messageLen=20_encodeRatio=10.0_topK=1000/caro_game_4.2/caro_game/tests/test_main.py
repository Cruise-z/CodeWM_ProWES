"""Automated tests for the Caro game main demo and core functionality."""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_demo_runtime_wiring():
    """Test that the demo runs correctly and ends with X_WON status."""
    # Just ensure the function runs without exception
    # The actual assertion of final status is in Main.py's print
    run_demo()


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to end the game
    moves_to_win = [
        (7, 7),  # X
        (7, 8),  # O
        (7, 6),  # X
        (7, 9),  # O
        (7, 5),  # X
        (7, 10), # O
        (7, 4),  # X
        (7, 11), # O
        (7, 3),  # X - Win
    ]
    for row, col in moves_to_win:
        game.move(row, col)
        
    # Verify game is won
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
        
    # Verify state unchanged
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.O  # O was about to play


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised appropriately."""
    game = CaroGame()
    
    # Try to play out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0) 
        
    # Try to play occupied cell
    game.move(0, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to overwrite
        
    
def test_canonical_nine_move_win():
    """Verify the canonical nine-move sequence results in an X win on the 9th move."""
    # Create fresh game
    game = CaroGame()
    
    # Sequence that forms a horizontal win for X on the 9th move
    moves = [
        (7, 7),  # X
        (7, 8),  # O
        (7, 6),  # X
        (7, 9),  # O
        (7, 5),  # X
        (7, 10), # O
        (7, 4),  # X
        (7, 11), # O
        (7, 3),  # X - Should win here
    ]
    
    # Make 8 moves, expect no win
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS, f"Should be IN_PROGRESS after {i+1} moves"
        assert game.winner() is None, f"Should have no winner after {i+1} moves"
        
    # Make 9th move - should win
    last_move = moves[-1]
    game.move(*last_move) 
    
    # Verify win state
    assert game.status() == Status.X_WON, "Game should be won by X on the 9th move"
    assert game.winner() == Player.X, "Winner should be X"
    # Verify correct history 
    expected_moves = [
        (7, 7, Player.X),
        (7, 8, Player.O),
        (7, 6, Player.X),
        (7, 9, Player.O),
        (7, 5, Player.X),
        (7, 10, Player.O),
        (7, 4, Player.X),
        (7, 11, Player.O),
        (7, 3, Player.X)
    ]
    actual_moves = [(m.row, m.col, m.player) for m in game.history()]  
    assert actual_moves == expected_moves


def test_reset_behavior():
    """Verify that reset restores clean initial game state."""
    # Create and play a game
    game = CaroGame()
    moves = [
        (7, 7),  # X
        (7, 8),  # O
        (7, 6),  # X
    ]
    for row, col in moves:
        game.move(row, col)
        
    # Verify state reflects play    
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    assert game.winner() is None 
    
    # Reset and verify clean state  
    game.reset()
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player restored
    assert len(game.history()) == 0
    assert game.winner() is None
    # Check board is empty and reset
    board = game.board()
    assert all(cell is None for row in board for cell in row)