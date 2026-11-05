"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as required by the protocol.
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
    assert isinstance(game, Game)


def test_tank_initialization():
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)
    assert tank._position == (0.0, 0.0)
    assert tank._direction == 0.0


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert projectile._position == (0.0, 0.0)
    assert projectile._direction == 0.0
    assert projectile._speed == 5.0


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized with default values."""
    state = State()
    assert state is not None
    assert isinstance(state, State)
    expected_state = {
        'score': 0,
        'health': 100,
        'level': 1,
        'game_over': False
    }
    assert state.get_state() == expected_state


def test_collision_detection():
    """Test the collision detection logic with a simple case."""
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.5))
    collision = Collision()
    
    # Test collision when projectile is close to tank
    result = collision.detect(tank, projectile)
    assert result is True


def test_state_update():
    """Test basic state update functionality."""
    state = State()
    
    # Test incrementing score
    initial_score = state.get_state()['score']
    state.increment_score(10)
    assert state.get_state()['score'] == initial_score + 10
    
    # Test updating health
    initial_health = state.get_state()['health']
    state.update_health(-20)
    assert state.get_state()['health'] == initial_health - 20
    
    # Test setting game over
    state.set_game_over(True)
    assert state.is_game_over() is True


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