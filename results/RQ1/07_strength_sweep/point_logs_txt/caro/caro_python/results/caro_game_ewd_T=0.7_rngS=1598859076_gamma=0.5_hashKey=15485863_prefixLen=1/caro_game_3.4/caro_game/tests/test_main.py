"""Automated tests verifying the runtime wiring and core behaviors of the Caro game.

This test suite focuses on protocol compliance, ensuring that:
- The canonical demo runs correctly and produces expected outcomes
- Validation precedence is properly enforced
- The canonical nine-move horizontal win works as intended
- Reset behavior correctly restores the initial game state
- Error conditions are properly raised and handled
"""

import pytest
from typing import List

# Import test targets
from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the canonical demo runs correctly and produces a win for X."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify that the last move was indeed at (7, 4) by X
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 4
    assert last_move.player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and force it into a won state
    game = CaroGame()
    
    # Make moves to create a win for X
    moves = [
        (7, 0),  # X plays at (7, 0)
        (8, 0),  # O plays at (8, 0)
        (7, 1),  # X plays at (7, 1)
        (8, 1),  # O plays at (8, 1)
        (7, 2),  # X plays at (7, 2)
        (8, 2),  # O plays at (8, 2)
        (7, 3),  # X plays at (7, 3)
        (8, 3),  # O plays at (8, 3)
        (7, 4),  # X plays at (7, 4) - wins here
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # At this point, the game should be in X_WON status
    assert game.status() == Status.X_WON
    
    # Try making another move - this should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 5)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised correctly for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test move on already occupied cell
    game.move(7, 7)  # Make first move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to reoccupy same cell
        

def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical nine-move sequence results in a win on the ninth move."""
    game = CaroGame()
    
    # Test each move in the canonical sequence
    moves = [
        (7, 0),  # X plays at (7, 0)
        (8, 0),  # O plays at (8, 0)
        (7, 1),  # X plays at (7, 1)
        (8, 1),  # O plays at (8, 1)
        (7, 2),  # X plays at (7, 2)
        (8, 2),  # O plays at (8, 2)
        (7, 3),  # X plays at (7, 3)
        (8, 3),  # O plays at (8, 3)
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # All moves before the ninth should be in progress
        assert game.status() == Status.IN_PROGRESS
        # History should contain exactly i+1 moves after i+1 moves
        assert len(game.history()) == i + 1
    
    # Now play the ninth and final move that causes a win
    game.move(7, 4)  # X plays at (7, 4) - wins here
    
    # The game should now be in X_WON status
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset behavior correctly restores the initial game state."""
    game = CaroGame()
    
    # Make some moves to change the state
    moves = [
        (7, 0),  # X plays at (7, 0)
        (8, 0),  # O plays at (8, 0)
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Verify that we've changed the state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # The game should be reset to the initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Should default to first player
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # The board should be completely empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None
            

def test_game_initialization() -> None:
    """Test that a newly created game has correct initial state."""
    game = CaroGame()
    
    # Check initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Board should be initialized with correct size
    board_snapshot = game.board()
    assert len(board_snapshot) == 15  # Default size
    assert len(board_snapshot[0]) == 15  # Default size
    for row in board_snapshot:
        for cell in row:
            assert cell is None
            

def test_history_contains_correct_moves() -> None:
    """Test that history accurately records all moves made in proper sequence."""
    game = CaroGame()
    
    moves = [
        (7, 0, Player.X),  # X plays at (7, 0)
        (8, 0, Player.O),  # O plays at (8, 0)
        (7, 1, Player.X),  # X plays at (7, 1)
    ]
    
    for row, col, player in moves:
        game.move(row, col)
        # Each move should be added to history
        assert len(game.history()) == len(moves) 
        # The latest move in history should match the last played one
        latest_move = game.history()[-1]
        assert latest_move.row == row
        assert latest_move.col == col
        assert latest_move.player == player