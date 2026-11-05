"""Automated tests for the Caro game main module and core functionality."""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and produces expected outcome."""
    # Run the demo as defined in Main.py
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 4


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to reach a win state for X
    moves = [(7, 0), (7, 5), (7, 1), (7, 6), (7, 2), (7, 7), (7, 3), (7, 8), (7, 4)]
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over (X won)
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if the move is valid, GameOverError should take precedence
    # We'll try an out-of-bounds move, which should still raise GameOverError
    with pytest.raises(GameOverError):
        game.move(20, 20)


def test_invalid_move_errors():
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move (negative index)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test out-of-bounds move (beyond board size)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test valid move (should succeed)
    game.move(7, 7)
    
    # Test move on occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence results in a horizontal win for X."""
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical nine-move sequence
    moves = [
        (7, 0),  # X
        (7, 5),  # O
        (7, 1),  # X
        (7, 6),  # O
        (7, 2),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 4),  # X - This completes a horizontal line of 5
    ]
    
    # Play first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # Verify game continues in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.current_player() == (Player.O if i % 2 == 0 else Player.X)
    
    # Make the 9th move which should result in a win for X
    game.move(*moves[-1])
    
    # Verify win condition
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history has correct number of moves
    assert len(game.history()) == 9
    
    # Verify all moves in history are correct
    expected_moves = [Move(row, col, player) for player, (row, col) in 
                      zip([Player.X, Player.O, Player.X, Player.O, Player.X,
                           Player.O, Player.X, Player.O, Player.X],
                          moves)]
    assert game.history() == expected_moves


def test_reset_behavior():
    """Test that reset restores the game to initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves to change the state
    moves = [(7, 0), (7, 5), (7, 1), (7, 6)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is in progress and has a history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 4
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify reset behavior
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None