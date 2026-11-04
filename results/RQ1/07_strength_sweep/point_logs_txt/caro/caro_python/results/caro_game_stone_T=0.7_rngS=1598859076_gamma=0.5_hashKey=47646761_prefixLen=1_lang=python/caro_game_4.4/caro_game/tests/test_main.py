"""Automated tests for the Caro game implementation.

This module contains protocol-level tests verifying:
- Runtime wiring via Main.run_demo()
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error paths (InvalidMoveError for out-of-bounds/occupied)
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and returns expected game state."""
    game = run_demo()
    
    # Verify the final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the board reflects the final state
    board_state = game.board()
    assert board_state[7][10] == Player.X  # Final winning move


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame()
    
    # Make a few moves to get into progress state
    game.move(7, 6)
    game.move(7, 5)
    
    # Verify game is in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Win the game
    game.move(7, 7)  # This should cause X to win
    assert game.status() == Status.X_WON
    
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 8)


def test_validation_precedence_invalid_move_after_game_over():
    """Test that GameOverError takes precedence even for InvalidMoves."""
    game = CaroGame()
    
    # Win the game
    game.move(7, 6)
    game.move(7, 5)
    game.move(7, 7)
    
    # Game should be won by X
    assert game.status() == Status.X_WON
    
    # Trying to make any move should raise GameOverError, not InvalidMoveError
    with pytest.raises(GameOverError):
        game.move(7, 8)


def test_invalid_move_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS games."""
    game = CaroGame()
    
    # Try making an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row 15 is out of bounds on a 15x15 board


def test_invalid_move_occupied_cell():
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS games."""
    game = CaroGame()
    
    # Occupy a cell
    game.move(7, 6)
    
    # Try to occupy the same cell again
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence leads to an X win on the ninth move."""
    game = CaroGame()
    
    # Execute the canonical sequence step-by-step
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10), # X - wins here
    ]
    
    # Verify game starts in progress
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Apply first 8 moves - no win
    for i, (row, col) in enumerate(moves[:-1], 1):
        game.move(row, col)
        # After 8 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        # Winner should be None
        assert game.winner() is None
    
    # Apply the final (ninth) move which causes a win
    game.move(7, 10)
    
    # Verify game is now won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores clean initial state.""" 
    game = CaroGame()
    
    # Perform some moves to establish state
    game.move(7, 6)
    game.move(7, 5)
    game.move(7, 7)
    
    # Verify game has moved
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player
    
    # Verify board is completely empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None
    

def test_reset_restores_first_player():
    """Test that reset properly restores first player even when the other player started."""
    game = CaroGame(first_player=Player.O)
    
    # Perform some moves
    game.move(7, 6)  # O makes the first move
    game.move(7, 5)  # X makes the second move
    
    # Verify game has moved and current player is X
    assert len(game.history()) == 2
    assert game.current_player() == Player.X
    
    # Reset the game
    game.reset()
    
    # Verify reset restored first player (O) and status
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.O  # Should be first player again
    

def test_game_initial_state():
    """Test that a newly constructed CaroGame has the expected initial state.""" 
    game = CaroGame()
    
    # Verify initial board is empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None
            
    # Verify initial status
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # Verify initial history is empty
    assert len(game.history()) == 0
    
    # Verify initial current player is X (default)
    assert game.current_player() == Player.X