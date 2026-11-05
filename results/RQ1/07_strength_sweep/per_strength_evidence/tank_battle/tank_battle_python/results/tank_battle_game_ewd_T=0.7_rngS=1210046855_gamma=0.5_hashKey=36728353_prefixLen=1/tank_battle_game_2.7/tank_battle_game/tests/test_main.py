"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    game = Game()
    assert game is not None
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_initialization():
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    assert tank is not None
    assert tank._position == (0.0, 0.0)
    assert tank._direction == 0.0


def test_tank_initialization_with_custom_values():
    """Test that the Tank class can be initialized with custom values."""
    tank = Tank(position=(10.0, 20.0), direction=45.0)
    assert tank._position == (10.0, 20.0)
    assert tank._direction == 45.0


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert projectile._position == (0.0, 0.0)
    assert projectile._velocity == (0.0, 0.0)


def test_projectile_initialization_with_custom_values():
    """Test that the Projectile class can be initialized with custom values."""
    projectile = Projectile(position=(5.0, 15.0), velocity=(2.0, 3.0))
    assert projectile._position == (5.0, 15.0)
    assert projectile._velocity == (2.0, 3.0)


def test_collision_detection():
    """Test the collision detection logic with simple cases."""
    collision = Collision()
    
    # Create a tank at origin
    tank = Tank(position=(0.0, 0.0))
    
    # Create a projectile at the same position (should collide)
    projectile = Projectile(position=(0.0, 0.0))
    assert collision.detect(tank, projectile) is True
    
    # Create a projectile at a distance (should not collide)
    projectile = Projectile(position=(2.0, 0.0))
    assert collision.detect(tank, projectile) is False


def test_state_initialization():
    """Test that the State class can be initialized with default values."""
    state = State()
    assert state is not None
    expected_data = {
        'score': 0,
        'health': 100,
        'level': 1,
        'game_over': False,
        'winner': None
    }
    assert state._game_data == expected_data


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_move_method_exists():
    """Test that the Tank class has a move method."""
    tank = Tank()
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))


def test_tank_fire_method_exists():
    """Test that the Tank class has a fire method."""
    tank = Tank()
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'fire'))


def test_projectile_move_method_exists():
    """Test that the Projectile class has a move method."""
    projectile = Projectile()
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))


def test_projectile_interact_method_exists():
    """Test that the Projectile class has an interact method."""
    projectile = Projectile()
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'interact'))


def test_collision_detect_method_exists():
    """Test that the Collision class has a detect method."""
    collision = Collision()
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))


def test_state_update_method_exists():
    """Test that the State class has an update method."""
    state = State()
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))