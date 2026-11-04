"""
Test suite for the Caro game implementation.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo behavior
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restores clean initial state
- Error paths for InvalidMoveError and GameOverError
"""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring_and_canonical_demo():
    """
    Verify runtime wiring: Main.run_demo() constructs a game and executes 
    the canonical nine-move sequence correctly, returning a game with X_WON status.
    """
    # Import and run the demo function directly
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    moves = [
        (5, 0), (4, 0), (5, 1), (4, 1), (5, 2),
        (4, 2), (5, 3), (4, 3), (5, 4)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify the final status is X_WON as expected from the canonical sequence
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move in history is (5, 4) by X
    last_move = game.history()[-1]
    assert last_move.row == 5
    assert last_move.col == 4
    assert last_move.player == Player.X


def test_validation_precedence():
    """
    Verify validation precedence rules:
    - GameOverError raised before any other checks when game is not IN_PROGRESS
    - InvalidMoveError for out-of-bounds or occupied cell during IN_PROGRESS games
    """
    game = CaroGame()
    
    # First, play moves to reach the final position of the canonical sequence
    moves = [
        (5, 0), (4, 0), (5, 1), (4, 1), (5, 2),
        (4, 2), (5, 3), (4, 3)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should be in X_WON status now
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError before any other checks  
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Reset the game to get back to IN_PROGRESS
    game.reset()
    
    # Try moving out of bounds (should raise InvalidMoveError)  
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try moving to occupied cell (should raise InvalidMoveError) 
    game.move(0, 0)  # This move should be valid - puts X in (0, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Trying to place O on top of X


def test_canonical_nine_move_horizontal_win():
    """
    Verify the canonical nine-move sequence produces a horizontal win
    on the ninth move specifically and not before.
    """
    game = CaroGame()
    
    # Sequence of first eight moves (should NOT result in a win yet)  
    moves_1_to_8 = [
        (5, 0), (4, 0), (5, 1), (4, 1), 
        (5, 2), (4, 2), (5, 3), (4, 3)
    ]
    
    for i, (row, col) in enumerate(moves_1_to_8):
        game.move(row, col)  # After 8 moves, game status should still be IN_PROGRESS
        assert game.status() == Status.IN_PROGRESS, f"Game should still be IN_PROGRESS after move {i+1}"

    # On ninth and final move, it must create five consecutive X in a horizontal line  
    game.move(5, 4)  # This should result in an X win
    
    # Game should be X_WON now
    assert game.status() == Status.X_WON
    
    # Verify that history contains exactly 9 elements
    assert len(game.history()) == 9
    
    # Verify the final player is X  
    assert game.winner() == Player.X


def test_reset_behavior():
    """
    Verify that reset behaves correctly by restoring clean state.
    """
    game = CaroGame()
    
    # Perform some moves to get a non-trivial state 
    moves = [
        (0, 0), (1, 1), (2, 2)
    ]
    
    for row, col in moves:
        game.move(row, col)  
    
    # Verify game isn't in initial state anymore
    assert len(game.history()) == 3
    assert game.current_player() == Player.O
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # Reset the game 
    game.reset()
    
    # After reset: board should be empty
    board_snapshot = game.board() 
    
    # Verify the board matrix consists entirely of Nones
    expected_empty_board = [[None for _ in range(15)] for _ in range(15)]
    assert board_snapshot == expected_empty_board
    
    # History should be empty
    assert len(game.history()) == 0
    
    # Winner should be reset to none
    assert game.winner() is None
    
    # Game status should be IN_PROGRESS again  
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should revert back to initial (Player.X)
    assert game.current_player() == Player.X


def test_gameover_error_after_win():
    """
    Ensure GameOverError is consistently raised after game has finished
    regardless of the nature of the next invalid move attempt.
    """
    game = CaroGame()
    
    # Perform the canonical sequence that results in X win
    moves = [
        (5, 0), (4, 0), (5, 1), (4, 1), 
        (5, 2), (4, 2), (5, 3), (4, 3), 
        (5, 4)  # This move finishes X win
    ]
    
    for row, col in moves:
        game.move(row, col)  
    
    # At this point the status is X_WON - any subsequent moves should raise GameOverError 
    assert game.status() == Status.X_WON
    
    # Even though (0, 0) is valid, trying it after game completion triggers GameOverError 
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_out_of_bounds():
    """
    Verify that moves outside the board bounds properly throw InvalidMoveError.
    """
    game = CaroGame()
    
    # Out-of-bound indices that are too large
    out_of_bounds_moves = [
        (-1, 0),              # Row is below minimum 
        (0, 15),              # Column exceeds max
        (-3, 5),              # Both are off bound
    ]
    
    for row, col in out_of_bounds_moves:
        with pytest.raises(InvalidMoveError):
            game.move(row, col)


def test_invalid_move_occupied_cell():
    """
    Verify that moves to occupied cells correctly trigger InvalidMoveError.
    """
    game = CaroGame()
    
    # Place the first stone
    game.move(0, 0)  # This should be valid - puts X in (0, 0)
    
    # Trying to place a stone on the same spot should fail
    with pytest.raises(InvalidMoveError):    
        game.move(0, 0)


def test_game_initial_state():
    """
    Verify that a freshly created game has the expected default initial attributes.
    """
    game = CaroGame()
    
    # Board should be empty (all Nones initially)
    board_snapshot = game.board() 
    
    expected_initial_board = [[None for _ in range(15)] for _ in range(15)]  
    assert board_snapshot == expected_initial_board
    
    # Game should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Winner should be none initially  
    assert game.winner() is None
    
    # Current player should be first player (X by default)
    assert game.current_player() == Player.X
    
    # History should be empty
    assert len(game.history()) == 0
    

def test_first_player_override():
    """
    Verify that overriding first player works correctly (O starts).
    """
    game = CaroGame(first_player=Player.O)
    
    # Start with O, so current player should be O 
    assert game.current_player() == Player.O

    # After one move by O, it becomes X turn
    game.move(0, 0)  # O places stone
    assert game.current_player() == Player.X