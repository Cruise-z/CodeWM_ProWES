"""Protocol-level pytest verifying runtime wiring and core rules."""

import sys
from typing import Any, cast

# Import required modules
import Main
import caro
from caro.errors import GameOverError, InvalidMoveError
from caro.types import Player, Status


def test_runtime_wiring() -> None:
    """Test basic runtime wiring: import Main and caro; construct and run demo; assert final status X_WON."""
    # Verify we can import everything correctly
    assert hasattr(Main, "run_demo")
    assert hasattr(caro, "CaroGame")
    assert hasattr(caro, "Player")
    assert hasattr(caro, "Status")
    assert hasattr(caro, "Move")
    assert hasattr(caro.errors, "InvalidMoveError")
    assert hasattr(caro.errors, "GameOverError")

    # Run the demo
    final_game = Main.run_demo()
    
    # Verify final state
    assert final_game.status() == Status.X_WON
    assert final_game.current_player() == Player.X


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other checks; InvalidMoveError for out-of-bounds/occupied on an IN_PROGRESS game without changing state."""
    game = caro.CaroGame()
    
    # Test GameOverError before other checks (after game ends)
    moves_to_win = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8),
        (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Game should be over now
    try:
        game.move(0, 0)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected
    
    # Verify game state unchanged (should still be X_WON)
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X
    
    # Test InvalidMoveError for out-of-bounds on an IN_PROGRESS game
    game.reset()
    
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
        
    # Verify game still IN_PROGRESS and state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    
    # Test InvalidMoveError for occupied cell on an IN_PROGRESS game
    game.move(7, 7)  # First move
    
    try:
        game.move(7, 7)  # Same cell again
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected
        
    # Verify game still IN_PROGRESS and only one move played
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.winner() is None


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth."""
    game = caro.CaroGame()
    
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8),
        (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Verify no win before 9th move
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
            assert game.winner() is None
        
        # Verify win on 9th move
        if i == 8:
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test reset behavior: empty board, cleared history/winner, status IN_PROGRESS, first player restored."""
    game = caro.CaroGame(first_player=Player.O)
    
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8),
        (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.O
    assert len(game.history()) == 0
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None