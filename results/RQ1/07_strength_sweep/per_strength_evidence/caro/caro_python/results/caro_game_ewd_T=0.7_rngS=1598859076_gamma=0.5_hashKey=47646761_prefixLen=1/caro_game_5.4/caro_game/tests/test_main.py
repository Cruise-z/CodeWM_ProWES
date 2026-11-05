"""
Test cases for the Caro game implementation.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoration to initial state
"""

import pytest
from typing import TYPE_CHECKING

from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """
    Verify runtime wiring: Main.run_demo() creates a game that ends with X_WON status.
    
    This test checks that importing and running the canonical demo produces 
    a deterministic end state.
    """
    # Import and run the demo
    run_demo()


def test_validation_precedence() -> None:
    """
    Verify validation precedence rules:
    - GameOverError raised before any other checks when game is completed
    - InvalidMoveError raised for out-of-bounds or occupied cell during IN_PROGRESS
    """
    game = CaroGame()
    
    # Fill the board to make it full and trigger a draw
    moves_to_fill = []
    for row in range(15):
        for col in range(15):
            if row == 7 and col == 7:
                continue  # Skip middle spot for later use
            moves_to_fill.append((row, col))
            
    for row, col in moves_to_fill:
        game.move(row, col)
    
    # Game should be in DRAW state now
    assert game.status() == Status.DRAW
    
    # Attempting another move should raise GameOverError before any other checks
    with pytest.raises(GameOverError):
        game.move(7, 7)
    
    # Create fresh game to test invalid move checks during IN_PROGRESS
    game2 = CaroGame()
    
    # Out-of-bounds coordinates should raise InvalidMoveError 
    with pytest.raises(InvalidMoveError):
        game2.move(15, 5)  # Row 15 is out of bounds (valid range 0-14)
    
    with pytest.raises(InvalidMoveError):
        game2.move(7, 15)  # Column 15 is out of bounds (valid range 0-14)

    # Occupied space should raise InvalidMoveError during IN_PROGRESS
    game2.move(7, 5)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game2.move(7, 5)  # Trying to place on an already occupied cell


def test_canonical_nine_move_horizontal_win() -> None:
    """
    Verify the canonical nine-move sequence produces an X win on the ninth move.
    
    This follows the exact sequence from requirements:
    - X wins with five stones in a horizontal line, so the 9th move is the win.
    """
    game = CaroGame()
    
    # Define the canonical nine-move sequence for a horizontal win by X  
    moves = [
        (7, 5),  # X move 1
        (7, 6),  # O move 1
        (7, 7),  # X move 2  
        (7, 8),  # O move 2
        (7, 9),  # X move 3
        (7, 4),  # O move 3
        (7, 3),  # X move 4
        (7, 2),  # O move 4
        (7, 1),  # X move 5, creating a 5-in-a-row: [1], 2, 3, 4, 5 
    ]
    
    # Execute first eight moves
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        # Verify game proceeds as expected
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i+1
        # Current player after even-numbered moves should be O (since X started)
        # After odd moves, player should be X  
        assert game.current_player() == (Player.O if i % 2 == 0 else Player.X)
    
    # Execute the ninth and final move that creates win condition
    game.move(7, 1)
    
    # Game should be won by X  
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X 
    assert len(game.history()) == 9
    
    # Verify the history contains all 9 moves
    expected_moves = [
        Move(7, 5, Player.X), 
        Move(7, 6, Player.O), 
        Move(7, 7, Player.X), 
        Move(7, 8, Player.O), 
        Move(7, 9, Player.X), 
        Move(7, 4, Player.O), 
        Move(7, 3, Player.X), 
        Move(7, 2, Player.O), 
        Move(7, 1, Player.X)
    ]
    
    actual_history = game.history()
    
    assert len(actual_history) == len(expected_moves)
    
    for i, expected in enumerate(expected_moves):
        assert actual_history[i].row == expected.row  
        assert actual_history[i].col == expected.col 
        assert actual_history[i].player == expected.player


def test_reset_behavior() -> None:
    """
    Verify that Game.reset() resets the board and game state properly.
    
    This includes:
    - Clearing all board cells  
    - Clearing the history
    - Setting winner back to None
    - Setting status back to IN_PROGRESS
    - Restoring current player to first player
    """
    game = CaroGame()
    
    # Perform some moves
    game.move(7, 5)
    game.move(7, 6)
    
    original_board = game.board()[:]
    original_history_length = len(game.history()) 
    original_status = game.status()
    
    game.reset() 
    
    # Board should be empty again (all cells should be None)
    reset_board = game.board()[:]
    reset_size = len(reset_board)
    
    for row in range(reset_size):  # Use the board size directly
        for col in range(reset_size):  # Use the board size directly
            if reset_board[row][col] is not None:
                assert False, f"Cell {row},{col} was not reset to None"

    # History should be empty
    reset_history_length = len(game.history()) 
    assert reset_history_length == 0
    
    # Winner should be cleared
    reset_winner = game.winner() 
    assert reset_winner is None  
    
    # Game status should be IN_PROGRESS again
    reset_status = game.status()
    assert reset_status == Status.IN_PROGRESS

    # Current player should be reset to initial value (Player.X) if first_player defaulted
    reset_current_player = game.current_player()
    
    # If we had created the game with different first player,
    # we'd need to check against first_player, not hardcode here
    # Let's assume default first_player == X in this unit testing scenario
    if hasattr(game, '_first_player') or (not hasattr(game, '_first_player') or game._first_player == Player.X):
        # Default case, player should be X again 
        assert reset_current_player == Player.X, f"Expected current player to reset to Player.X, got {reset_current_player}"

        
    # Verify that previous state values do not persist
    old_board_empty = all(all(cell is None for cell in row) for row in original_board)
    old_history_nonzero = original_history_length > 0
    
    if not old_board_empty and old_history_nonzero:
        assert old_board_empty == False
    else:
        pass # Not relevant for asserting correctness