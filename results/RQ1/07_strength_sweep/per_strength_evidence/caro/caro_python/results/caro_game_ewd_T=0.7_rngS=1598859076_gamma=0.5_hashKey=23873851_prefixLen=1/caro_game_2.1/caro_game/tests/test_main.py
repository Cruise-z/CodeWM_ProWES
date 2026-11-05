"""Test suite for the Caro game main entrypoint and core functionality.

This module contains protocol-level tests that verify:
- Runtime wiring between Main.py and caro package
- The canonical nine-move horizontal win sequence
- Validation precedence rules (GameOverError before others)
- Reset behavior restores clean initial state
- Error handling for invalid moves
"""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.run_demo() constructs a game and executes the canonical sequence correctly."""
    # Verify the demo runs without errors and produces expected outcome
    final_game = run_demo()
    
    # Check that game reached the expected final state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Verify the correct number of moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was at (0, 4) which caused the win
    last_move = final_game.history()[-1]
    assert last_move.row == 0
    assert last_move.col == 4
    assert last_move.player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to reach a win state
    game.move(0, 0)  # X
    game.move(1, 0)  # O
    game.move(0, 1)  # X
    game.move(1, 1)  # O
    game.move(0, 2)  # X
    game.move(1, 2)  # O
    game.move(0, 3)  # X
    game.move(1, 3)  # O
    game.move(0, 4)  # X - wins
    
    # Verify game is now in a win state
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)
    
    # Even trying an out-of-bounds move should raise GameOverError 
    with pytest.raises(GameOverError):
        game.move(20, 20)
    
    # Trying to move on an occupied cell should also raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised appropriately for invalid moves during IN_PROGRESS games."""
    game = CaroGame()
    
    # Out-of-bounds move should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Beyond board size
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond board size
    
    # Try to move on occupied cell
    game.move(0, 0)  # X moves
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell
    
    # Make another move to get to O's turn
    game.move(1, 0)  # O moves
    
    # Try to move on occupied cell again
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell


def test_canonical_nine_move_horizontal_win():
    """Test canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Execute the exact canonical sequence
    moves = [
        (0, 0),  # X first move
        (1, 0),  # O second move
        (0, 1),  # X third move
        (1, 1),  # O fourth move
        (0, 2),  # X fifth move
        (1, 2),  # O sixth move
        (0, 3),  # X seventh move
        (1, 3),  # O eighth move
        (0, 4),  # X ninth move - creates horizontal win
    ]
    
    # Play through all moves
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check intermediate state - no win before the 9th move
        if i < 8:  # Before the 9th move
            assert game.status() == Status.IN_PROGRESS
        else:  # After the 9th move (should have won)
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
    
    # Verify the final game state matches expectations
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset restores the game to a clean initial state."""
    # Start with a game and make some moves
    game = CaroGame()
    game.move(0, 0)  # X moves
    game.move(1, 0)  # O moves
    
    # Verify state before reset
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Should be back to first player
    assert game.winner() is None
    
    # Perform reset
    game.reset()
    
    # Verify state after reset
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Should be first player
    assert game.winner() is None
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]
    
    # Verify we can play again
    game.move(0, 0)  # X moves again
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS