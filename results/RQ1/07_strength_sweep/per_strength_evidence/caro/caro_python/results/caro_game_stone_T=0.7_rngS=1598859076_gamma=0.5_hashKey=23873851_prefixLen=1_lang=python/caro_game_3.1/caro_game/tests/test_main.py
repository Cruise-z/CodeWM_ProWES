"""Automated tests for the Caro game main entrypoint and core functionality.

This module verifies the runtime wiring, canonical win behavior,
validation precedence, reset functionality, and error handling
of the Caro game implementation.
"""

import pytest
from typing import List, Tuple

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected final state."""
    # Execute the demo
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has exactly 9 moves in history
    assert len(final_game.history()) == 9
    
    # Verify the winner is X
    assert final_game.winner() == Player.X
    
    # Verify the current player is still X (since game ended)
    assert final_game.current_player() == Player.X
    
    # Verify the board shows the correct state
    board_state = final_game.board()
    assert board_state[7][0] == Player.X  # First move
    assert board_state[7][4] == Player.X  # Last move that caused win


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Play until game ends (win by X)
    moves_to_win = [(7, 0), (6, 0), (7, 1), (6, 1), (7, 2), (6, 2), (7, 3), (6, 3), (7, 4)]
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Verify game is now in X_WON status
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify the game state didn't change
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X

    # Try to make an out-of-bounds move on a completed game - should still raise GameOverError
    with pytest.raises(GameOverError):
        game.move(-1, 0)
    
    # Try to make an occupied cell move on a completed game - should still raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 0)  # Already occupied by X


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised appropriately during IN_PROGRESS games."""
    game = CaroGame()
    
    # Try to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to make an out-of-bounds move (other direction)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Try to make an out-of-bounds move (column)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Try to make an out-of-bounds move (negative column)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    # Play a valid move to get to a known state
    game.move(7, 7)  # This should work fine
    
    # Try to play on an occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Already occupied by X
    
    # Verify the move didn't change the board or history
    assert len(game.history()) == 1
    assert game.board()[7][7] == Player.X
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the precise sequence of nine moves that leads to a horizontal X win."""
    game = CaroGame()
    
    # The exact canonical sequence for a horizontal X win
    moves: List[Tuple[int, int]] = [(7, 0), (6, 0), (7, 1), (6, 1), (7, 2), (6, 2), (7, 3), (6, 3), (7, 4)]
    
    # Play moves one by one and verify game state progression
    for i, (row, col) in enumerate(moves):
        # The first 8 moves shouldn't result in a win
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
            assert game.winner() is None
        else:
            # The 9th move should result in X winning
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
        
        # Execute the move
        game.move(row, col)
        
        # Verify the move was recorded correctly
        history = game.history()
        assert len(history) == i + 1
        last_move = history[-1]
        assert last_move.row == row
        assert last_move.col == col
        assert last_move.player == (Player.X if i % 2 == 0 else Player.O)
        
        # Verify board reflects the move
        assert game.board()[row][col] == last_move.player
    
    # Verify the final state
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert game.current_player() == Player.X  # Not toggled because game ended


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Start with a fresh game
    original_game = CaroGame(first_player=Player.O)
    
    # Perform a few moves to get it into a non-initial state
    original_game.move(7, 7)
    original_game.move(6, 6)
    
    # Verify it's in progress
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.current_player() == Player.X  # Since O started
    assert len(original_game.history()) == 2
    assert original_game.winner() is None
    
    # Store board and history before reset
    board_before = original_game.board()
    history_before = original_game.history()
    first_player_before = original_game.current_player()
    
    # Reset the game
    original_game.reset()
    
    # Verify state is restored to initial conditions
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.current_player() == first_player_before  # Should be O
    assert original_game.winner() is None
    assert len(original_game.history()) == 0
    
    # Verify board is cleared
    board_after = original_game.board()
    assert len(board_after) == 15
    assert len(board_after[0]) == 15
    for row in board_after:
        for cell in row:
            assert cell is None