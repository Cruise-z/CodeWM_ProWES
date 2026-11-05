"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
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


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # Verify that the run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement_and_firing():
    """Test that Tank has move and fire methods."""
    tank = Tank()
    
    # Verify that the tank has the required methods
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'move'))
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement_and_interaction():
    """Test that Projectile has move and interact methods."""
    projectile = Projectile()
    
    # Verify that the projectile has the required methods
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'move'))
    assert callable(getattr(projectile, 'interact'))


def test_collision_detection():
    """Test that Collision has a detect method."""
    collision = Collision()
    
    # Verify that the collision detector has the required method
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))


def test_state_management():
    """Test that State has an update method."""
    state = State()
    
    # Verify that the state manager has the required method
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))


def test_basic_runtime_wiring():
    """Test basic runtime wiring by ensuring all components can be imported and instantiated."""
    # Import and instantiate all components
    game_components = [
        Game,
        Tank,
        Projectile,
        Collision,
        State
    ]
    
    for component in game_components:
        # Test instantiation
        instance = component()
        assert instance is not None
        assert isinstance(instance, component)


def test_core_rule_simple_collision_detection():
    """Test one small core rule: collision detection returns a boolean."""
    collision = Collision()
    
    # Call the detect method and verify it returns a boolean
    result = collision.detect()
    assert isinstance(result, bool)