"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game engine
including runtime wiring, validation precedence, canonical win sequences,
and reset functionality.
"""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected results."""
    # Import and run the demo function from Main.py
    final_game = run_demo()
    
    # Verify the final game state is correct
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert final_game.history()[-1].player == Player.X
    
    # Verify the board reflects the final state
    board_state = final_game.board()
    assert board_state[7][7] == Player.X  # Last move should be at (7,7)
    

def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to reach a win state
    moves = [(7, 3), (7, 4), (7, 5), (7, 6), (7, 7)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify the game is now in X_WON status
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError before any other checks
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify the game state hasn't changed
    assert game.status() == Status.X_WON
    assert len(game.history()) == 5


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions."""
    game = CaroGame()
    
    # Try to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Make a valid move to occupy a cell
    game.move(7, 7)
    
    # Try to make a move to the same cell (occupied)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Verify the game state is unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Execute moves one by one, checking game state at each step
    x_moves = [
        (7, 3), (7, 4), (7, 5), (7, 6), (7, 7),
        (6, 3), (8, 3), (5, 3), (9, 3)
    ]
    
    # All moves before the 9th should keep game in progress
    for i, (row, col) in enumerate(x_moves[:-1]):  # All but the last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
        
    # The 9th move should result in a win
    game.move(9, 3)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that the reset function properly restores the game to initial state."""
    game = CaroGame()
    
    # Make several moves to change the game state
    moves = [(7, 3), (7, 4), (6, 3)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify the game is no longer in progress
    assert game.status() != Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify the game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None