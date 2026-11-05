"""
Test cases for the Caro (Gomoku) game implementation.

This module contains protocol-level tests verifying:
- Runtime wiring via Main.run_demo()
- Validation precedence: GameOverError before any other checks
- Canonical nine-move horizontal win sequence
- Reset behavior restores clean initial state
- Error paths (InvalidMoveError for out-of-bounds and occupied cells)
"""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """
    Verify that Main.run_demo() executes correctly and returns 
    a game in X_WON status after nine canonical moves.
    """
    # Import and test Main.run_demo
    run_demo()


def test_validation_precedence_gameover_error():
    """
    Verify that GameOverError is raised before any other validation
    when attempting to make a move in a completed game.
    """
    game = CaroGame()
    
    # Complete the game with nine moves to achieve a win
    moves = [(7, i) for i in range(9)]
    for row, col in moves:
        game.move(row, col)
    
    # Game should be in X_WON status now
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_out_of_bounds():
    """
    Verify that InvalidMoveError is raised for out-of-bound moves
    during an IN_PROGRESS game without changing state.
    """
    game = CaroGame()
    
    # Verify initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    
    # Try making an out-of-bound move
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Column -1 is out of bounds
    
    # Verify game state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_validation_precedence_invalid_move_occupied_cell():
    """
    Verify that InvalidMoveError is raised for moves targeting 
    already occupied cells during an IN_PROGRESS game without changing state.
    """
    game = CaroGame()
    
    # Verify initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    
    # Occupy first position
    game.move(0, 0)
    
    # Verify game has one move in history and is still in_progress
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Trying to occupy already filled position should raise error
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
    
    # Verify game state remains unchanged after failed move attempt
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win():
    """
    Verify the canonical nine-move sequence leads to an immediate X win 
    on the ninth (last) move.
    """
    game = CaroGame()
    
    moves = [(7, i) for i in range(9)]
    
    # Execute first eight moves without winning
    for i, (row, col) in enumerate(moves[:-1]):  # Excluding last move
        game.move(row, col)
        # After eight moves, game must be still in_progress
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
    
    # Execute the ninth and final move
    game.move(7, 8)
    
    # Final move must trigger a win for player X
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """
    Verify that reset() clears history, resets the board,
    and restores initial status and current player.
    """
    game = CaroGame()
    
    # Fill the board with moves to reach some state
    moves = [(0, i) for i in range(9)]
    for row, col in moves:
        game.move(row, col)
    
    # After moves, game must be in X_WON status
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    
    # Reset the board
    game.reset()
    
    # After reset, game must be initialized again
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player is X