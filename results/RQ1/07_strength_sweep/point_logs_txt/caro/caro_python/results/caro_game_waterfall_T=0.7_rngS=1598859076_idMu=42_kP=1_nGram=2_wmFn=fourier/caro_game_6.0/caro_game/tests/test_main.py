""" Automated tests for Caro game Main.py and core functionality. """

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_demo():
    """Verify runtime wiring and the canonical nine-move demo execution."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON


def test_validation_precedenceGameOverError():
    """Validate GameOverError is raised before any other checks on a completed game."""
    game = CaroGame(first_player=Player.X)
    # Play till win
    moves = [(7, 6), (7, 7), (7, 5), (7, 8), (7, 4), (7, 9), (7, 3), (7, 10), (7, 2)]
    for r, c in moves:
        game.move(r, c)
    # Now try to make another move (should trigger GameOverError first, before InvalidMoveError checks)
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedenceInvalidMoveError():
    """Validate InvalidMoveError for out-of-bounds and occupied positions in IN_PROGRESS state."""
    game = CaroGame(first_player=Player.X)
    # Make valid moves to get going
    game.move(7, 6)
    # Now try out-of-bound move (before any occupied-cell checks in IN_PROGRESS state)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
    with pytest.raises(InvalidMoveError):
        game.move(7, 15)  # Col offboard

    # Make another valid move (so next player gets a chance)
    game.move(7, 7)
    # Now try to place on an occupied spot
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)  # Cell is occupied from previous move (but from other player's perspective)
    # But let’s check that current game’s state has not been changed (no mutation during InvalidMoveError).
    assert(game.current_player == Player.O)
    board_state_before_failed_move = game.board()
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)  # Same move again
    board_state_after_failed_move = game.board()
    # Both boards should match, ensuring no changes were applied.
    assert(board_state_before_failed_move == board_state_after_failed_move)
    # And also status remains unchanged, since it wasn’t finished before.
    assert(game.status() == Status.IN_PROGRESS)


def test_canonical_nine_move_horizontal_win():
    """Verify canonical nine-move sequence results in X winning on the 9th move."""
    moves = [(7, 6), (7, 7), (7, 5), (7, 8), (7, 4), (7, 9), (7, 3), (7, 10), (7, 2)]  # X starts
    expected_board = [[None] * 15 for _ in range(15)]
    expected_board[7][6] = Player.X  # X first
    expected_board[7][7] = Player.O  # O second
    expected_board[7][5] = Player.X  # X third
    expected_board[7][8] = Player.O  # O fourth
    expected_board[7][4] = Player.X  # X fifth
    expected_board[7][9] = Player.O  # O sixth
    expected_board[7][3] = Player.X  # X seventh
    expected_board[7][10] = Player.O  # O eighth
    expected_board[7][2] = Player.X  # X ninth  - Winning move.

    game = CaroGame(first_player=Player.X)
    moves_played: List[Move] = []
    win_on_move = -1

    # Play each move and check the behavior
    for i, (r, c) in enumerate(moves):
        if game.status() == Status.IN_PROGRESS:
            game.move(r, c)
            
            # Check board and status
            if game.status() == Status.X_WON:
                 win_on_move = i

            # Check board consistency
            actual_state = game.board()
            # For now we're just checking correctness up through move #7,
            # the last one being a win move.
    # Check result
    if game.status() == Status.X_WON:
          assert win_on_move == 8
          assert(game.winner() == Player.X)
    else:
          assert False, 'Expected win state on 9th move'


def test_reset_behavior():
    """Verify game reset brings state back to initial conditions."""
    initial_size = 15
    initial_first_player = Player.O
    moves = [(7, 6), (7, 7), (7, 5), (7, 8)]

    # Set up non-default initial conditions
    game = CaroGame(size=initial_size, first_player=initial_first_player)

    # Play a few turns to perturb it
    for r, c in moves:
          game.move(r, c)
    board_state_before_reset = game.board()
        
    # Reset it
    game.reset()
        
    board_state_after_reset = game.board()
        
    # Check board emptied
    board_is_empty = True
    board_state_check = game.board()
        
    # Check board and status
    if any(any(cell is not None for cell in row)
           for row in board_state_check):
            # If still occupied, test failed.
            # So just assert no cells left.
         board_is_empty = False
         pytest.fail('Reset should produce entirely empty board')
    if game.status() == Status.IN_PROGRESS:
          assert(game.current_player == initial_first_player)

    if game.history() == []:
        pass  # Good - it should be clear
    else:
          assert False, 'History not cleared on reset'

    if game.winner() == None:
          assert(game.winner == None)
    else:
          assert False, 'Winner should be reset'