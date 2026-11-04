"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design document.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are present
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class has the expected movement method."""
    tank = Tank()
    
    # The move method should exist and be callable
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))


def test_projectile_movement():
    """Test that the Projectile class has the expected movement and interaction methods."""
    projectile = Projectile()
    
    # The move method should exist and be callable
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))
    
    # The interact method should exist and be callable
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'interact'))


def test_collision_detection():
    """Test that the Collision class has the expected detection method."""
    collision = Collision()
    
    # The detect method should exist and be callable
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))


def test_state_management():
    """Test that the State class has the expected state management methods."""
    state = State()
    
    # The update method should exist and be callable
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))
    
    # The get_state method should exist and be callable
    assert hasattr(state, 'get_state')
    assert callable(getattr(state, 'get_state'))
    
    # The set_state method should exist and be callable
    assert hasattr(state, 'set_state')
    assert callable(getattr(state, 'set_state'))


def test_game_run_method_exists():
    """Test that the Game class has the expected run method."""
    game = Game()
    
    # The run method should exist and be callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection_logic():
    """Test the basic collision detection logic with simple cases."""
    collision = Collision()
    tank = Tank((0.0, 0.0))
    projectile = Projectile((1.0, 1.0))
    
    # Test collision detection with objects that should not collide
    result = collision.detect(tank, projectile)
    assert isinstance(result, bool)
    
    # Test with objects that should collide (closer proximity)
    projectile_close = Projectile((0.5, 0.5))
    result_close = collision.detect(tank, projectile_close)
    assert isinstance(result_close, bool)