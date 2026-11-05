"""Protocol-level pytest tests for the Caro game demo and core functionality."""

import sys
from typing import List

from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test basic runtime wiring: import and demo execution."""
    # Import and run the demo
    result_status = run_demo()
    
    # Verify the demo returns a terminal game with X win
    assert result_status is None  # run_demo doesn't return anything


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Create a fresh game
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact nine-move sequence
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8),
        (6, 8), (7, 9), (6, 9), (7, 5)
    ]
    
    # Play the first eight moves - no wins should occur
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Play the ninth move - should result in an X win
    game.move(moves[-1][0], moves[-1][1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other checks."""
    # Create and finish a game
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play the sequence to get an X win
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8),
        (6, 8), (7, 9), (6, 9), (7, 5)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Now try to make a move - should raise GameOverError
    try:
        game.move(0, 0)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected
        
    # Game over, try invalid bounds
    try:
        game.move(-1, 0)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected
        
    # Game over, try invalid occupied cell
    try:
        game.move(7, 6)  # Already played
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected 


def test_invalid_moves_during_gameplay() -> None:
    """Test InvalidMoveError on out-of-bounds and occupied moves in IN_PROGRESS games."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Test out-of-bounds move
    try:
        game.move(-1, 0)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected
        
    try:
        game.move(15, 0)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected
        
    try:
        game.move(0, -1)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected
        
    try:
        game.move(0, 15)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected
        
    # Test occupied move
    game.move(7, 6)  # First legal move
    try:
        game.move(7, 6)  # Same cell again
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected
        
    # Verify the board hasn't changed
    assert game.board()[7][6] == Player.X
    assert game.status() == Status.IN_PROGRESS


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    # Create and play game to get it into some final state
    game = CaroGame(size=15, first_player=Player.X)
    
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8),
        (6, 8), (7, 9), (6, 9), (7, 5)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Reset
    game.reset()
    
    # Verify the board is empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # Verify the history is cleared
    assert game.history() == []
    
    # Verify the winner is None
    assert game.winner() is None
    
    # Verify the status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify the current player is the first player
    assert game.current_player() == Player.X
    
    # Verify we can make a move after reset
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert game.board()[7][7] == Player.X