"""
Automated tests for the Caro game runtime and core logic.

This module verifies:
1. Runtime wiring: Main.py executes correctly and produces expected outcome
2. Validation precedence: GameOverError before other validations
3. Canonical nine-move horizontal win: No win before ninth, immediate win on ninth
4. Reset behavior: Clean initial state restoration
5. Error paths: InvalidMoveError for out-of-bounds/occupied
"""

import sys
from typing import List

# Import modules as specified in the task
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.py constructs and runs the canonical demo correctly."""
    # Execute the demo as Main.py would
    final_game = run_demo()
    
    # Verify final status is X_WON (as per canonical sequence)
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the final player is X (as X started and won)
    assert final_game.current_player() == Player.X
    
    # Verify the winner is X
    assert final_game.winner() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations if game is over."""
    # Setup: Create a won game
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence (results in X win)
    positions = [
        (7, 0), (8, 0), (7, 1), (8, 1), (7, 2),
        (8, 2), (7, 3), (8, 3), (7, 4)
    ]
    
    for row, col in positions:
        game.move(row, col)
    
    # At this point, game should be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting a move after game is over should raise GameOverError
    # regardless of coordinates being valid or not
    try:
        game.move(0, 0)  # Valid coordinates but game is over
        assert False, "Expected GameOverError to be raised"
    except GameOverError:
        # Expected
        pass
    except Exception as e:
        assert False, f"Wrong exception type raised: {type(e).__name__}"


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised appropriately during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test 1: Out-of-bounds move
    try:
        game.move(-1, 0)  # Invalid row
        assert False, "Expected InvalidMoveError for out-of-bounds move"
    except InvalidMoveError:
        # Expected
        pass
    except Exception as e:
        assert False, f"Wrong exception type raised: {type(e).__name__}"
    
    # Test 2: Out-of-bounds move (column)
    try:
        game.move(0, 15)  # Invalid col
        assert False, "Expected InvalidMoveError for out-of-bounds move"
    except InvalidMoveError:
        # Expected
        pass
    except Exception as e:
        assert False, f"Wrong exception type raised: {type(e).__name__}"

    # Test 3: Occupied cell move
    # First, make a valid move to occupy a cell
    game.move(0, 0)  # Valid initial move
    
    # Now try to move to the same cell
    try:
        game.move(0, 0)  # Cell already occupied
        assert False, "Expected InvalidMoveError for occupied cell"
    except InvalidMoveError:
        # Expected
        pass
    except Exception as e:
        assert False, f"Wrong exception type raised: {type(e).__name__}"
    
    # Verify that the game state was unchanged after invalid move attempts
    # Game should still be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should still be X
    assert game.current_player() == Player.X


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence that results in a horizontal win on the ninth move."""
    game = CaroGame()
    
    # The exact sequence that leads to X win horizontally
    positions = [
        (7, 0), (8, 0), (7, 1), (8, 1), (7, 2),
        (8, 2), (7, 3), (8, 3), (7, 4)
    ]
    
    # Make each move in turn and verify no win until the final one
    for i, (row, col) in enumerate(positions):
        # Verify no win before ninth move
        if i < 8:  # Not the ninth move yet
            assert game.status() == Status.IN_PROGRESS
        
        # Make the move
        game.move(row, col)
        
        # After making a move, game should be in progress unless this is the ninth
        if i < 8:  # Not the ninth move yet
            # Verify no win and continuing play
            assert game.status() == Status.IN_PROGRESS
        else:
            # This should be the ninth move which results in a win
            assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that the reset method properly restores the game to initial clean state."""
    game = CaroGame()
    
    # First, carry out the canonical nine-move sequence
    positions = [
        (7, 0), (8, 0), (7, 1), (8, 1), (7, 2),
        (8, 2), (7, 3), (8, 3), (7, 4)
    ]
    
    # Make some moves to populate history and change game state
    original_moves = []
    for row, col in positions:
        game.move(row, col)
        original_moves.append((row, col))
    
    # Verify the game is in a won state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Now reset the game
    game.reset()
    
    # Verify the board is completely empty
    board_state = game.board()
    # Check that no cell contains a player
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify the history is now empty
    assert game.history() == []
    
    # Verify the winner is None
    assert game.winner() is None
    
    # Verify the game status is back to IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify the current player is back to the first player (X)
    assert game.current_player() == Player.X
    
    # Verify the board is of correct size
    # The default size of the board is 15
    expected_size = 15
    actual_size = len(game.board())
    assert actual_size == expected_size
    
    # The board should be all None
    expected_board = [[None for _ in range(expected_size)] for _ in range(expected_size)]
    assert game.board() == expected_board


def test_final_game_after_reset():
    """Test that a freshly reset game behaves correctly for its initial state."""
    game = CaroGame()
    
    # Reset the game
    game.reset()
    
    # Verify initial conditions
    # Game is in progress
    assert game.status() == Status.IN_PROGRESS
    
    # No winner initially
    assert game.winner() is None
    
    # First player is X
    assert game.current_player() == Player.X
    
    # History is empty
    assert game.history() == []
    
    # Board should be initialized properly (all None)
    board_state = game.board()
    expected_size = 15
    assert len(board_state) == expected_size
    
    # Each row should be the right length
    for row in board_state:
        assert len(row) == expected_size
    
    # Each cell should be None
    for row in board_state:
        for cell in row:
            assert cell is None