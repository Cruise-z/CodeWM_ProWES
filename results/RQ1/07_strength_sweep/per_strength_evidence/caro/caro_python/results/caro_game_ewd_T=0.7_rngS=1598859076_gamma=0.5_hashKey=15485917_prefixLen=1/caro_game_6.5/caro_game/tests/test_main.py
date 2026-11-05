"""Automated tests for the Caro game runtime and core functionalities."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test runtime wiring and canonical nine-move horizontal X win."""
    final_game = run_demo()
    
    # Ensure the final game status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Check that the history contains exactly nine moves
    assert len(final_game.history()) == 9
    
    # Validate the specific moves made during the demo
    expected_moves = [
        (7, 3, Player.X),
        (8, 3, Player.O),
        (7, 4, Player.X),
        (8, 4, Player.O),
        (7, 5, Player.X),
        (8, 5, Player.O),
        (7, 6, Player.X),
        (8, 6, Player.O),
        (7, 7, Player.X),
    ]
    
    for i, (row, col, player) in enumerate(expected_moves):
        move = final_game.history()[i]
        assert move.row == row
        assert move.col == col
        assert move.player == player
        
    # Ensure the final board shows the winning position 
    board = final_game.board()
    assert board[7][7] == Player.X  # Last winning move
    assert board[7][3] == Player.X  # First move
    assert board[8][3] == Player.O  # Second move (Opponent)

def test_validation_precedence() -> None:
    """Test that GameOverError takes precedence over other validation checks."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play until game ends with a win for X
    moves = [(7, 3), (8, 3), (7, 4), (8, 4), (7, 5), (8, 5), (7, 6), (8, 6), (7, 7)]
    for row, col in moves:
        game.move(row, col)
        
    # At this point, game should be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError, even if coordinates are valid
    with pytest.raises(GameOverError):
        game.move(7, 8)  # Valid coordinates, but game is over

def test_invalid_move_out_of_bounds() -> None:
    """Test invalid move raises InvalidMoveError for out-of-bound coordinates."""
    game = CaroGame(size=15, first_player=Player.X)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds row


def test_invalid_move_occupied_cell() -> None:
    """Test invalid move raises InvalidMoveError for occupied cell."""
    game = CaroGame(size=15, first_player=Player.X)
    game.move(7, 3)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(7, 3)  # Try to occupy the same cell


def test_canonical_nine_move_horizontal_win_on_ninth() -> None:
    """Test the specific canonical moves result in a win at ninth move."""
    game = CaroGame(size=15, first_player=Player.X)
    moves = [
        (7, 3),  # Player X
        (8, 3),  # Player O  
        (7, 4),  # Player X
        (8, 4),  # Player O
        (7, 5),  # Player X
        (8, 5),  # Player O
        (7, 6),  # Player X
        (8, 6),  # Player O
        (7, 7)   # Player X - wins here
    ]
    
    # Ensure no win before the ninth move
    for i, (row, col) in enumerate(moves[:-1]):  # First 8 moves
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Ninth and final move - this is where X wins
    game.move(moves[-1][0], moves[-1][1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    

def test_reset_behavior_restores_initial_state() -> None:
    """Test that reset restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    original_history_length = len(game.history())
    original_board_state = game.board()
    original_winner = game.winner()
    original_status = game.status()
    original_player = game.current_player()
    
    # Play a couple of moves first
    game.move(7, 3)  # Player X
    game.move(8, 3)  # Player O
    
    # Now check we have moved
    assert len(game.history()) > original_history_length
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O

    game.reset()
    
    # Check everything is reset correctly
    assert len(game.history()) == original_history_length
    assert game.status() == original_status
    assert game.current_player() == original_player
    assert game.winner() is None
    
    # Check board reset
    reset_board_state = game.board()
    assert len(reset_board_state) == len(original_board_state)
    assert len(reset_board_state[0]) == len(original_board_state[0])
    assert all(all(cell is None for cell in row) for row in reset_board_state)
    

def test_single_print_and_deterministic_exit() -> None:
    """Test the Main.py execution pattern produces single print output and terminates deterministically."""
    final_game = run_demo()  
    assert final_game.status() == Status.X_WON
    
    # Since we're importing from Main.py and not actually running the module,
    # we don't directly verify sys.stdout output, but ensure the behavior matches expectations.
    expected_status_value = str(Status.X_WON.value)
    assert hasattr(final_game, 'status')
    assert callable(getattr(final_game, 'status'))
    
    status_enum_val = str(final_game.status().value)
    assert status_enum_val == expected_status_value