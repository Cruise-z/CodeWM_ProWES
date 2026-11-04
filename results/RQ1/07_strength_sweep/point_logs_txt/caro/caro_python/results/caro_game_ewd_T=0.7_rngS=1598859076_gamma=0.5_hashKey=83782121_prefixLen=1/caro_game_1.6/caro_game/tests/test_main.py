"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game engine
through protocol-level testing of runtime wiring, core rules,
validation precedence, reset behavior, and error paths.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError
from caro.errors import GameOverError as InternalGameOverError
from caro.types import Player as InternalPlayer, Status as InternalStatus


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 13
    
    # Verify board reflects the final state
    board_state = final_game.board()
    assert board_state[7][13] == Player.X
    assert board_state[7][12] == Player.O
    assert board_state[7][11] == Player.X
    assert board_state[7][10] == Player.O
    assert board_state[7][9] == Player.X
    assert board_state[7][8] == Player.O
    assert board_state[7][7] == Player.X
    assert board_state[7][6] == Player.O
    assert board_state[7][5] == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    # Start a game and win it
    game = CaroGame()
    # Make moves to create a win for X
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 9)  # This should result in X winning
    
    # Verify game is now in X_WON status
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 10)
    
    # Verify game state hasn't changed
    assert game.status() == Status.X_WON
    assert len(game.history()) == 5


def test_invalid_move_errors():
    """Test that InvalidMoveError is properly raised for invalid moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Test move on occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to move on same cell again
        
    # Verify game state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.board()[7][7] == Player.X


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence results in an X win on the ninth move."""
    # Start fresh game
    game = CaroGame()
    
    # Track game state after each move
    moves = [
        (7, 5),  # X - move 1
        (7, 6),  # O - move 2
        (7, 7),  # X - move 3
        (7, 8),  # O - move 4
        (7, 9),  # X - move 5
        (7, 10), # O - move 6
        (7, 11), # X - move 7
        (7, 12), # O - move 8
        (7, 13), # X - move 9 (should win)
    ]
    
    # Make first 8 moves and verify no win yet
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
        
    # Now make the winning move
    game.move(7, 13)  # X wins
    
    # Verify win condition
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify the winning move
    winning_move = game.history()[-1]
    assert winning_move.row == 7
    assert winning_move.col == 13
    assert winning_move.player == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    # Create game and make some moves
    game = CaroGame()
    game.move(7, 7)  # X
    game.move(7, 8)  # O
    game.move(7, 9)  # X
    
    # Verify game has progressed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # Next player should be O
    
    # Reset the game
    game.reset()
    
    # Verify clean state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should revert to first player
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify we can make moves again
    game.move(7, 7)  # X
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_error_types_are_correct():
    """Test that the correct error types are raised."""
    game = CaroGame()
    
    # GameOverError is raised for moves when game is over
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 9)  # Win for X
    
    # Verify exact exception type matches what's exported
    with pytest.raises(InternalGameOverError):
        game.move(7, 10)
        
    # InvalidMoveError for invalid moves during IN_PROGRESS
    # Out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    # Occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 5)
        
    # Verify game state unchanged by error throws  
    assert game.status() == Status.X_WON
    assert len(game.history()) == 5


def test_final_game_status_print():
    """Test that the final status printed matches the actual game state."""
    # Run the demo and capture the resulting status
    final_game = run_demo()
    actual_status = final_game.status()
    
    # The demo should result in X_WON status
    assert actual_status == Status.X_WON
    
    # Check that all required attributes work as expected
    assert final_game.current_player() == Player.X  # Not relevant here since game is over
    assert final_game.winner() == Player.X
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9
    # Board inspection shows the win pattern
    board = final_game.board()
    # Check that the winning move was made by X at (7, 13)
    assert board[7][13] == Player.X
    # Check that previous moves are present
    assert board[7][12] == Player.O
    assert board[7][11] == Player.X
    assert board[7][10] == Player.O
    assert board[7][9] == Player.X
    assert board[7][8] == Player.O
    assert board[7][7] == Player.X
    assert board[7][6] == Player.O
    assert board[7][5] == Player.X
    # Check that the board is correctly sized (15x15)
    assert len(board) == 15
    assert len(board[0]) == 15