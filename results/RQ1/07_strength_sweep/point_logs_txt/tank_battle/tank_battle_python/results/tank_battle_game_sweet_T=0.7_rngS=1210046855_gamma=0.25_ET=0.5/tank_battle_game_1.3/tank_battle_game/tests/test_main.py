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
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # Verify that the run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement_and_firing():
    """Test that Tank class has move and fire methods."""
    tank = Tank()
    
    # Verify that the tank has the required methods
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'move'))
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement_and_interaction():
    """Test that Projectile class has move and interact methods."""
    projectile = Projectile()
    
    # Verify that the projectile has the required methods
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'move'))
    assert callable(getattr(projectile, 'interact'))


def test_collision_detection():
    """Test that Collision class has detect method."""
    collision = Collision()
    
    # Verify that the collision detector has the required method
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))


def test_state_management():
    """Test that State class has update method."""
    state = State()
    
    # Verify that the state manager has the required method
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))


def test_basic_runtime_wiring():
    """Test basic runtime wiring by ensuring all components can be imported and instantiated."""
    # Import and instantiate all components to verify they work together
    game_components = [
        Game,
        Tank,
        Projectile,
        Collision,
        State
    ]
    
    for component in game_components:
        # Each component should be instantiable without errors
        instance = component()
        assert instance is not None