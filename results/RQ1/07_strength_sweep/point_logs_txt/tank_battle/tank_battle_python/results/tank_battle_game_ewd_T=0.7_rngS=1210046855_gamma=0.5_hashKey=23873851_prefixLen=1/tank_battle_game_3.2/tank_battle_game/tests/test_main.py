"""Protocol-level test for the tank battle game.

This test ensures basic runtime wiring and one small core rule work correctly.
"""

import sys
from unittest.mock import patch

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game object can be initialized successfully."""
    game = Game()
    assert game is not None
    assert isinstance(game, Game)


def test_tank_initialization():
    """Test that the Tank object can be initialized successfully."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)


def test_projectile_initialization():
    """Test that the Projectile object can be initialized successfully."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)


def test_collision_initialization():
    """Test that the Collision object can be initialized successfully."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State object can be initialized successfully."""
    state = State()
    assert state is not None
    assert isinstance(state, State)


def test_tank_movement():
    """Test that the Tank can move successfully."""
    tank = Tank()
    initial_position = tank.get_position()
    tank.move()
    new_position = tank.get_position()
    assert new_position != initial_position
    assert new_position[0] == initial_position[0] + 1
    assert new_position[1] == initial_position[1] + 1


def test_tank_firing():
    """Test that the Tank can fire successfully."""
    tank = Tank()
    assert not tank.has_fired()
    tank.fire()
    assert tank.has_fired()


def test_projectile_movement():
    """Test that the Projectile can move successfully."""
    projectile = Projectile()
    initial_position = projectile.get_position()
    projectile.move()
    new_position = projectile.get_position()
    assert new_position != initial_position
    assert new_position[0] == initial_position[0] + 2
    assert new_position[1] == initial_position[1] + 2


def test_collision_detection():
    """Test that Collision can detect collisions correctly."""
    collision = Collision()
    tank_pos = (1, 1)
    proj_pos = (1, 1)
    assert collision.detect(tank_pos, proj_pos) is True
    
    proj_pos = (2, 2)
    assert collision.detect(tank_pos, proj_pos) is False


def test_state_updates():
    """Test that State can update and retrieve states correctly."""
    state = State()
    assert state.get() is None
    state.update("start")
    assert state.get() == "start"
    state.update("running")
    assert state.get() == "running"


def test_game_run_success():
    """Test that Game.run() executes successfully and returns 'success'."""
    game = Game()
    result = game.run()
    assert result == "success"


def test_main_function_success():
    """Test that the main function runs successfully."""
    with patch('sys.exit') as mock_exit:
        # Mock the Game.run() method to avoid actual execution
        with patch.object(Game, 'run', return_value='success'):
            from Main import main
            result = main()
            assert result == "success"
            mock_exit.assert_called_once_with(0)


def test_main_function_error_handling():
    """Test that the main function handles exceptions correctly."""
    with patch('sys.exit') as mock_exit:
        # Mock the Game.run() method to raise an exception
        with patch.object(Game, 'run', side_effect=Exception("Test error")):
            from Main import main
            result = main()
            assert result == "error"
            mock_exit.assert_called_once_with(1)