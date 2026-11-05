"""
Test cases for the Caro (Gomoku) game implementation.

This module contains protocol-level tests verifying:
- Runtime wiring via Main.run_demo()
- Validation precedence: GameOverError before any other checks
- Canonical nine-move horizontal win sequence
- Reset behavior restores clean initial state
- Error paths (InvalidMoveError for out-of-bounds/occupied)
"""

import pytest
from tests.test_main import Main
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that Main.run_demo correctly wires the game and achieves X_WON."""
    game = Main.run_demo()
    
    # Verify the final state is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the final player is X (since last move was made by X)
    assert game.current_player() == Player.X


def test_validation_precedence():
    """
    Test validation precedence:
    - GameOverError raised before any other checks when game is completed
    - InvalidMoveError for out-of-bounds and occupied on an IN_PROGRESS game
    """
    game = CaroGame()
    
    # Fill the board to trigger a draw
    moves_to_fill_board = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (1, 0), (1, 1), (1, 2), (1, 3), (1, 4),
        (2, 0), (2, 1), (2, 2), (2, 3), (2, 4),
        (3, 0), (3, 1), (3, 2), (3, 3), (3, 4),
        (4, 0), (4, 1), (4, 2), (4, 3), (4, 4),
    ]
    
    for row, col in moves_to_fill_board:
        game.move(row, col)
    
    # Game should be in DRAW state now
    assert game.status() == Status.DRAW

    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError) as excinfo:
        game.move(0, 5)
    
    # Verify the error is of the expected type
    assert isinstance(excinfo.value, GameOverError)

    # Create a fresh game to test invalid move validation
    game2 = CaroGame()
    
    # Making an illegal move (occupied spot) should raise InvalidMoveError
    game2.move(0, 0)  # This should work
    with pytest.raises(InvalidMoveError) as excinfo:
        game2.move(0, 0)  # This should fail
    
    # Verify the error is of the expected type
    assert isinstance(excinfo.value, InvalidMoveError)
    
    # Making an illegal move (out of bounds) should raise InvalidMoveError
    with pytest.raises(InvalidMoveError) as excinfo:
        game2.move(15, 0)  # Out of bounds (15 is not valid for 15x15 board)
    
    # Verify the error is of the expected type
    assert isinstance(excinfo.value, InvalidMoveError)


def test_canonical_nine_move_horizontal_win():
    """
    Verify the canonical nine-move sequence produces a horizontal win
    on the ninth (last) move, with the win appearing only then.
    """
    game = CaroGame()
    
    moves = [
        (7, 5),  # X move
        (7, 6),  # O move
        (7, 4),  # X move
        (7, 7),  # O move
        (7, 3),  # X move
        (7, 8),  # O move
        (7, 2),  # X move
        (7, 9),  # O move
    ]
    
    # Execute first 8 moves
    for row, col in moves:
        game.move(row, col)
        # After 8 moves, game status should still be IN_PROGRESS
        assert game.status() == Status.IN_PROGRESS
        # After 8 moves, there should be 8 history items
        assert len(game.history()) == 8

    # On 9th move, X should create horizontal win
    game.move(7, 1)  # X move that creates win
    
    # After 9th move, game status should be X_WON
    assert game.status() == Status.X_WON
    # After 9th move, there should be 9 history items
    assert len(game.history()) == 9
    # Winner should be X
    assert game.winner() == Player.X


def test_reset_behavior():
    """
    Verify reset cleans board, clears history and resets game to initial
    state including status, winner, and starting player.
    """
    game = CaroGame()
    
    moves = [
        (0, 5),  # X move
        (0, 6),  # O move
    ]
    
    # Execute a few moves
    for row, col in moves:
        game.move(row, col)
    
    # Verify game state before reset
    assert len(game.history()) == 2
    assert game.current_player() == Player.X  # O's move last, so X should be next
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    game.reset()  # Reset the board
        
    # Verify game has returned to initial state
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Reset restores first player
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    # Board should be empty
    matrix = game.board()  # This calls board() which delegates to _board.to_matrix()
    for row in range(len(matrix)):
        for col in range(len(matrix[row])):
            assert matrix[row][col] is None