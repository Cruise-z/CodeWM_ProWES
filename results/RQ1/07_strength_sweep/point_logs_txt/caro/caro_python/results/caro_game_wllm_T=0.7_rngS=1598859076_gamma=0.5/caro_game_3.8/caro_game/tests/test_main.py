"""
Protocol-level pytest verifying runtime wiring and core rules.

Tests cover:
- Runtime wiring: import Main and caro; construct and run canonical nine-move demo
- Canonical nine-move horizontal win: no win before ninth, immediate win on ninth
- Validation precedence: GameOverError before other validations
- Reset behavior: empty board, cleared history/winner, status IN_PROGRESS, first player restored
"""

import pytest

from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that Main.py constructs and runs the canonical nine-move demo correctly."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame(first_player=Player.X)
    
    # Play moves until win
    moves = [(7, 4), (6, 4), (7, 5), (6, 5), (7, 6), (6, 6), (7, 7), (6, 7), (7, 8)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X

    # Trying to move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)

    # Trying to move on out of bound coordinates on finished game should still raise GameOverError
    with pytest.raises(GameOverError):
        game.move(-1, 0)

    # Trying to move on occupied cell on finished game should still raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 4)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact canonical nine-move sequence for horizontal win."""
    game = CaroGame(first_player=Player.X)
    
    # Verify initial state
    assert game.current_player() == Player.X
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.history() == []
    
    # Play the first 8 moves without win
    moves = [(7, 4), (6, 4), (7, 5), (6, 5), (7, 6), (6, 6), (7, 7), (6, 7)]
    expected_statuses_before_ninth = [Status.IN_PROGRESS] * 8
    expected_players_before_ninth = [Player.O, Player.X, Player.O, Player.X, Player.O, Player.X, Player.O, Player.X]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Check status and player before ninth move
        assert game.status() == expected_statuses_before_ninth[i], f"Status changed incorrectly at move {i+1}"
        assert game.current_player() == expected_players_before_ninth[i], f"Player didn't change on move {i+1}"
    
    # Now make the ninth move which results in a win
    game.move(7, 8)  
    # Check that the game is now won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # Check the history contains all 9 moves
    assert len(game.history()) == 9
    # Check that the final move in the history is the winning move
    last_move = game.history()[-1]
    assert last_move == Move(7, 8, Player.X)


def test_reset_behavior() -> None:
    """Test that the reset method properly reinitializes the game state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves to change the game state
    game.move(7, 4)
    game.move(6, 4)
    
    # Verify the game has moved
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  
    assert game.winner() is None
    assert len(game.history()) == 2
    # Verify board is not empty
    board_state = game.board()
    assert board_state[7][4] == Player.X
    assert board_state[6][4] == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify the reset state matches initial conditions
    assert game.current_player() == Player.X  # First player restored
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.history() == []  # History cleared
    
    # Verify the board is completely empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify the board is the same size
    expected_size = 15
    assert len(board_state) == expected_size
    assert all(len(row) == expected_size for row in board_state)
    
    # Test that we can play another move after reset
    game.move(0, 0)
    assert game.current_player() == Player.O


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is correctly raised for various invalid cases."""
    game = CaroGame(first_player=Player.X)
    
    # Test out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0) 
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0) 
    with pytest.raises(InvalidMoveError):
        game.move(0, 15) 
    
    # Test occupied cell
    game.move(7, 7)  # Make a move
    with pytest.raises(InvalidMoveError):  # Try to move on the same spot
        game.move(7, 7) 
    
    # Test that the game state didn't change due to invalid move
    assert game.current_player() == Player.O  # It's O's turn
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    # History still has the first move
    assert len(game.history()) == 1  
    # The board reflects only the first move
    board_state = game.board()
    assert board_state[7][7] == Player.X
    # Other spots should be unoccupied
    assert board_state[7][8] is None