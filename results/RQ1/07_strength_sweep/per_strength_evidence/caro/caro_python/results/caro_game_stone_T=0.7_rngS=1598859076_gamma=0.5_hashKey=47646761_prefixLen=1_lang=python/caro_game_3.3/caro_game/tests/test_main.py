"""
Automated tests for the Caro game main module and core functionalities.

This module verifies:
1. Runtime wiring through Main.py execution
2. Canonical nine-move horizontal win sequence
3. Validation precedence (GameOverError before other checks)
4. Reset behavior restoring clean initial state
"""

import pytest

from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.py correctly wires up the canonical demo."""
    final_game = run_demo()
    
    # Verify the final game state matches expected outcome
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    history = final_game.history()
    assert len(history) == 9
    
    # Verify the last move was made by X (the winner)
    assert history[-1].player == Player.X
    assert history[-1].row == 7
    assert history[-1].col == 10


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame()
    
    # Win the game first
    game.move(7, 6)
    game.move(7, 5)
    game.move(7, 7)
    game.move(7, 4)
    game.move(7, 8)
    game.move(7, 3)
    game.move(7, 9)
    game.move(7, 2)
    game.move(7, 10)  # This should cause X to win
    
    # Verify game is now won
    assert game.status() == Status.X_WON
    
    # Try making another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify game state remains unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    

def test_invalid_move_errors_during_game():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied moves."""
    game = CaroGame()
    
    # Test out-of-bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell
    game.move(7, 6)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)  # Trying to occupy same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence results in a horizontal win on the ninth move."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact moves from the canonical sequence
    moves = [
        (7, 6),  # X move 1
        (7, 5),  # O move 1
        (7, 7),  # X move 2
        (7, 4),  # O move 2
        (7, 8),  # X move 3
        (7, 3),  # O move 3
        (7, 9),  # X move 4
        (7, 2),  # O move 4
        (7, 10), # X move 5 - wins here
    ]
    
    # Verify no win after 8 moves
    for i, (row, col) in enumerate(moves[:-1]):  # All but the last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # Make the 9th move that causes a win
    game.move(7, 10)
    
    # Verify win conditions
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify the win was correctly detected
    expected_last_move = Move(7, 10, Player.X)
    assert game.history()[-1] == expected_last_move


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Make some moves to change state
    game.move(7, 6)
    game.move(7, 5)
    game.move(7, 7)
    
    # Verify game has moved
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]
    
    # Verify we can continue playing after reset
    game.move(7, 6)
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS