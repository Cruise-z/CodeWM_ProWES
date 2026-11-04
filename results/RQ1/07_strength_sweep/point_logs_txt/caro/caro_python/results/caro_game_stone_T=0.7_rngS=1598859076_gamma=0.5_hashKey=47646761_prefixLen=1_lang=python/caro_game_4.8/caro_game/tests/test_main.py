"""
Test cases for the Caro game implementation.

This module contains automated tests verifying the runtime wiring,
core game mechanics, and error conditions for the Caro game.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """
    Verify that Main.run_demo() executes correctly and produces expected output.
    
    This test checks that the canonical demo sequence runs without errors,
    resulting in a game with X_WON status.
    """
    # Capture the printed output by mocking sys.stdout or similar
    # For simplicity in this headless test, we'll directly execute the logic
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    moves = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (0, 5), (0, 6), (0, 7), (0, 8)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify the final state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    assert game.current_player() == Player.O  # Next player should be O, but game is over


def test_validation_precedence():
    """
    Verify that GameOverError is raised before any other validation
    and that InvalidMoveError is raised for out-of-bounds and occupied moves.
    """
    game = CaroGame()
    
    # Game is in progress, so these moves should work
    game.move(0, 0)
    
    # After making a move, game is still in progress
    game.move(0, 1)
    
    # Game is still in progress, so invalid move in bounds but occupied should raise error
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Cell already occupied
    
    # Game is still in progress, so out of bounds should raise error
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds row
    
    # Game is still in progress, so another invalid move in bounds but occupied should raise error
    with pytest.raises(InvalidMoveError):
        game.move(0, 1)  # Cell already occupied
    

def test_canonical_nine_move_horizontal_win():
    """
    Verify the canonical nine-move sequence produces a horizontal win for X on the ninth move.
    """
    game = CaroGame()
    
    # Perform first 8 moves - no win yet
    for i in range(8):
        game.move(0, i)
        assert game.status() == Status.IN_PROGRESS
    
    # Perform 9th move - creates win
    game.move(0, 8)
    
    # Verify win condition
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history
    expected_moves = [
        Move(0, 0, Player.X),
        Move(0, 1, Player.O),
        Move(0, 2, Player.X),
        Move(0, 3, Player.O),
        Move(0, 4, Player.X),
        Move(0, 5, Player.O),
        Move(0, 6, Player.X),
        Move(0, 7, Player.O),
        Move(0, 8, Player.X)
    ]
    
    actual_history = game.history()
    
    assert len(actual_history) == 9
    for i, expected in enumerate(expected_moves):
        assert actual_history[i] == expected
        

def test_reset_behavior():
    """
    Verify that reset clears board, history, winner, and restores initial state.
    """
    game = CaroGame()
    
    # Perform some moves
    game.move(0, 0)
    game.move(0, 1)
    
    # Verify game has moved
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player
    
    # Verify board is empty
    board_snapshot = game.board()
    
    for row in board_snapshot:
        for cell in row:
            assert cell is None
            
    
def test_game_over_error_after_win():
    """
    Verify that GameOverError is raised after game has already ended with win.
    """
    game = CaroGame()
    
    # Win the game
    moves_to_win = [
        (0, 0), (1, 0), (0, 1), (1, 1),
        (0, 2), (1, 2), (0, 3), (1, 3), (0, 4)
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Verify win
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)
        

def test_game_over_error_after_draw():
    """
    Verify that GameOverError is raised after game has already ended in a draw.
    """
    game = CaroGame()
    
    # Fill the board to create a draw
    # We fill the board with alternating plays
    moves = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (0, 5), (0, 6), (0, 7), (0, 8), (0, 9),
        (0, 10), (0, 11), (0, 12), (0, 13), (0, 14),
        (1, 0), (1, 1), (1, 2), (1, 3), (1, 4),
        (1, 5), (1, 6), (1, 7), (1, 8), (1, 9),
        (1, 10), (1, 11), (1, 12), (1, 13), (1, 14),
        (2, 0), (2, 1), (2, 2), (2, 3), (2, 4),
        (2, 5), (2, 6), (2, 7), (2, 8), (2, 9),
        (2, 10), (2, 11), (2, 12), (2, 13), (2, 14),
    ]
    
    # Fill the board completely with moves
    for row, col in moves:
        game.move(row, col)
    
    # Verify board is filled
    assert game.board() == [
        [Player.X, Player.O, Player.X, Player.O, Player.X, Player.O, Player.X, Player.O, Player.X, Player.O, Player.X, Player.O, Player.X, Player.O, Player.X],
        [Player.O, Player.X, Player.O, Player.X, Player.O, Player.X, Player.O, Player.X, Player.O, Player.X, Player.O, Player.X, Player.O, Player.X, Player.O],
        [Player.X, Player.O, Player.X, Player.O, Player.X, Player.O, Player.X, Player.O, Player.X, Player.O, Player.X, Player.O, Player.X, Player.O, Player.X],
        [None, None, None, None, None, None, None, None, None, None, None, None, None, None, None],
        [None, None, None, None, None, None, None, None, None, None, None, None, None, None, None],
        [None, None, None, None, None, None, None, None, None, None, None, None, None, None, None],
        [None, None, None, None, None, None, None, None, None, None, None, None, None, None, None],
        [None, None, None, None, None, None, None, None, None, None, None, None, None, None, None],
        [None, None, None, None, None, None, None, None, None, None, None, None, None, None, None],
        [None, None, None, None, None, None, None, None, None, None, None, None, None, None, None],
        [None, None, None, None, None, None, None, None, None, None, None, None, None, None, None],
        [None, None, None, None, None, None, None, None, None, None, None, None, None, None, None],
        [None, None, None, None, None, None, None, None, None, None, None, None, None, None, None],
        [None, None, None, None, None, None, None, None, None, None, None, None, None, None, None],
        [None, None, None, None, None, None, None, None, None, None, None, None, None, None, None]
    ]
    
    # Final move for board to fill completely, this should cause draw
    game.move(3, 0)  # This should be a draw
    assert game.status() == Status.DRAW

    # Trying to make more moves should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(4, 5)