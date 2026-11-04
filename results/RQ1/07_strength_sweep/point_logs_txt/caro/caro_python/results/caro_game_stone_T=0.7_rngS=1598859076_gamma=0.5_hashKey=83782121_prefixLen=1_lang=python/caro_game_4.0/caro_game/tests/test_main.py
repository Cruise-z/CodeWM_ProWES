"""
Automated tests for the Caro game implementation.

This file contains pytest tests that verify:
- Runtime wiring: Main.py imports and runs correctly
- Core game mechanics: validation precedence, canonical wins, reset behavior
- Error conditions: GameOverError and InvalidMoveError handling
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.py imports correctly and runs the canonical demo."""
    # Import and run the demo as done in Main.py
    final_game = run_demo()
    
    # Verify final state is correct
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedenceGameOverError_first():
    """Test that GameOverError is raised before any other validation checks."""
    # Start a game and finish it
    game = CaroGame()
    # Make 9 moves to get to X_WON
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8)]
    for row, col in moves:
        game.move(row, col)
    
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedenceInvalidMoveError_bounds():
    """Test that InvalidMoveError is properly raised for out-of-bounds moves."""
    game = CaroGame()
    
    # Try to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row 15 is out of bounds on 15x15 board
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Column 15 is out of bounds on 15x15 board
    
    # Verify game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 0


def test_validation_precedenceInvalidMoveError_occupied():
    """Test that InvalidMoveError is properly raised for occupied cells."""
    game = CaroGame()
    
    # Make first move
    game.move(7, 0)
    
    # Try to make a move on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)
    
    # Verify game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Should be O's turn now
    assert len(game.history()) == 1  # Only one move made


def test_canonical_nine_move_horizontal_win():
    """Test the exact nine-move sequence produces a horizontal win for X."""
    # Replicate the exact sequence from Main.py
    game = CaroGame()
    
    # The sequence from main.py
    moves = [
        (7, 0),  # X places at (7, 0)
        (7, 1),  # O places at (7, 1)
        (7, 2),  # X places at (7, 2)
        (7, 3),  # O places at (7, 3)
        (7, 4),  # X places at (7, 4)
        (7, 5),  # O places at (7, 5)
        (7, 6),  # X places at (7, 6)
        (7, 7),  # O places at (7, 7)
        (7, 8),  # X places at (7, 8) - Win!
    ]
    
    # Check game state progression
    for i, (row, col) in enumerate(moves):
        # Check game is still in progress except on last move
        if i < 8:  # Not the last move
            assert game.status() == Status.IN_PROGRESS
        
        # Perform the move
        game.move(row, col)
        
        # Check game state changes correctly
        if i < 7:  # Not yet on win condition
            assert game.status() == Status.IN_PROGRESS
        elif i == 7:  # Just after 8th move
            assert game.status() == Status.IN_PROGRESS
        else:  # On 9th move (the winning move)
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
            assert len(game.history()) == 9
            
            # Verify exact win condition
            expected_history = [
                (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
                (7, 5), (7, 6), (7, 7), (7, 8)
            ]
            actual_history = [(m.row, m.col) for m in game.history()]
            assert actual_history == expected_history


def test_reset_behavior():
    """Test that reset restores game to clean initial state."""
    # Start a game and play some moves
    game = CaroGame()
    
    # Play several moves
    moves = [(7, 0), (7, 1), (7, 2)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is in expected intermediate state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # X went first, then O
    assert len(game.history()) == 3
    assert game.winner() is None
    
    # Now reset
    game.reset()
    
    # Verify game is fully reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Back to first player
    assert len(game.history()) == 0
    assert game.winner() is None
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None