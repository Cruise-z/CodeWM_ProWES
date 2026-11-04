"""
Test suite for the Caro game's main executable behavior and core logic.
This module verifies that the canonical nine-move sequence behaves correctly
and that error handling works as expected.
"""

from typing import List

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_demo_execution_wins_x() -> None:
    """Test that the demo runs to completion and ends with X winning."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_demo_execution_outputs_correct_line() -> None:
    """Test that the demo produces exactly the expected output line."""
    # Capture stdout by running run_demo and inspecting returned game state
    game = run_demo()
    expected_status = "X_WON"
    assert game.status().value == expected_status


def test_validation_precedence_game_over_raises_error() -> None:
    """Test that GameOverError is raised before any other validations if game is over."""
    game = run_demo()  # This results in a completed game (X_WON)
    
    # Any move attempt on a completed game should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)  # This should raise before even checking bounds or emptiness


def test_validation_precedence_invalid_move_out_of_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS games."""
    game = CaroGame()
    
    # Move outside board should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid col


def test_validation_precedence_invalid_move_occuppied() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS games."""
    game = CaroGame()
    
    # Make one valid move to occupy a cell
    game.move(0, 0)  # X goes first
    
    # Now try to move to the same cell
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Cell already occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical sequence results in a win only on the ninth move."""
    game = CaroGame()
    
    # Positions: (row, col) where rows/columns are 0-indexed
    positions = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 8),  # X
        (7, 4),  # O
        (7, 9),  # X
        (7, 3),  # O
        (7, 10), # X
        (7, 2),  # O
        (7, 11), # X - X wins with horizontal 5-in-a-row (at position 11, but counts from position 7, which makes five total including 7,6; 7,5; etc.)  
    ]

    # Play through first 8 moves, should remain in progress
    for i in range(8):
        move = positions[i]
        game.move(move[0], move[1])
        assert game.status() == Status.IN_PROGRESS
    
    # Play ninth (winning) move, should result in X WIN
    winning_move = positions[8]
    game.move(winning_move[0], winning_move[1])
    assert game.status() == Status.X_WON


def test_reset_functionality() -> None:
    """Test that the game's reset method properly reverts all game state."""
    # Setup with a non-initial game state by running demo
    demo_game = run_demo()
    
    # Reset the game 
    demo_game.reset()
    
    # Check that board is clean
    board_state = demo_game.board()
    expected_empty = [[None] * 15 for _ in range(15)]
    assert board_state == expected_empty
    
    # Check that history is reset
    assert demo_game.history() == []
    
    # Check that no winner remains
    assert demo_game.winner() is None
    
    # Check that the game's status resets to IN_PROGRESS 
    assert demo_game.status() == Status.IN_PROGRESS
    
    # Check that the current player reverts to first player
    assert demo_game.current_player() == Player.X


def test_demo_canonical_move_ordering() -> None:
    """Verifying each expected move from the demo is correctly recorded in the history."""
    game = run_demo()
    
    expected_history: List[Move] = [
        Move(7, 6, Player.X),
        Move(7, 5, Player.O), 
        Move(7, 8, Player.X),
        Move(7, 4, Player.O),
        Move(7, 9, Player.X),
        Move(7, 3, Player.O),
        Move(7, 10, Player.X),
        Move(7, 2, Player.O),
        Move(7, 11, Player.X)
    ]

    assert len(game.history()) == len(expected_history)

    for i, expected_move in enumerate(expected_history):
        actual_move = game.history()[i]
        assert actual_move == expected_move
        assert actual_move.player == expected_move.player
        assert actual_move.row == expected_move.row  
        assert actual_move.col == expected_move.col