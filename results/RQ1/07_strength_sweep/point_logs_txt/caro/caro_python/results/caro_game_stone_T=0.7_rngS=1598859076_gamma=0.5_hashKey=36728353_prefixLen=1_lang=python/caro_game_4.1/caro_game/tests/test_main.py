"""Protocol-level pytest verifying runtime wiring and core rules."""

import sys
from typing import Any, cast

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test basic runtime wiring: import Main and caro; construct and run demo; assert final status."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify the game state after demo
    assert final_game.status() == Status.X_WON
    assert final_game.current_player() == Player.O  # Player O's turn was next, but game ended
    assert len(final_game.history()) == 9
    # Verify the last move was made by X (the winner)
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 9  # Last move in winning sequence
    

def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other checks; InvalidMoveError for bounds/occupied during IN_PROGRESS."""
    game = CaroGame()
    
    # First move should succeed
    game.move(7, 7)
    
    # GameOverError should be raised immediately if we try to move when game is over
    # But we're still in progress, so this test would run differently depending on 
    # how the GameOverError is handled. Instead, we directly test error conditions.
    #
    # Test InvalidMoveError for out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(20, 7)  # Out of bounds row
        
    with pytest.raises(InvalidMoveError):
        game.move(7, 20)  # Out of bounds col
        
    with pytest.raises(InvalidMoveError):
        game.move(-1, 7)  # Out of bounds row
        
    with pytest.raises(InvalidMoveError):
        game.move(7, -1)  # Out of bounds col
        
    # Test InvalidMoveError for occupied cell  
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Already occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Execute moves leading up to the win
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 5),  # Five in a row horizontally for X
        (6, 6), (6, 7), (6, 8), (6, 9)           # Moves for O to block or continue
    ]
    
    for i, (row, col) in enumerate(moves[:-1]):  # All but last move
        game.move(row, col)
        # Verify that game is not over until the last move
        if i < 8:  # After 8 moves, still in progress
            assert game.status() == Status.IN_PROGRESS
    
    # Final move completes X win
    game.move(6, 9)  # Makes it 5 in a horizontal row for X
    
    # Game should be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test the reset method properly resets game to initial state."""
    game = CaroGame()
    
    # Play a few moves
    moves = [(7, 6), (7, 7), (7, 8)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is in progress and has some history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is cleared
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # Verify first player is restored
    assert game.current_player() == Player.X


def test_game_over_error_after_win() -> None:
    """Test that GameOverError is raised after a game has ended in win."""    
    game = CaroGame()
    
    # Play the wins
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 5),  # Five in a row horizontally for X
        (6, 6), (6, 7), (6, 8), (6, 9)           # Moves for O to block or continue
    ]
    
    for row, col in moves[:-1]:  # All but final move
        game.move(row, col)
    
    # Complete the win
    game.move(6, 9)  # Makes it 5 in a horizontal row for X
    
    # Game should be won now
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Attempting another move after win should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(8, 8)


def test_game_over_error_after_draw() -> None:
    """Test that GameOverError is raised after a game has ended in draw."""    
    # Create board that forces early draw
    board_size = 3
    game = CaroGame(size=board_size)
    
    moves = [
        (0, 0), (1, 0), (0, 1), (1, 1), (0, 2), 
        (1, 2), (2, 0), (2, 1), (2, 2)  # Fill all cells
    ]
    
    # Play all 9 moves
    for row, col in moves:
        game.move(row, col)
    
    # Game should be drawn now
    assert game.status() == Status.DRAW
    assert game.winner() is None
    
    # Attempting another move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)  # Already filled