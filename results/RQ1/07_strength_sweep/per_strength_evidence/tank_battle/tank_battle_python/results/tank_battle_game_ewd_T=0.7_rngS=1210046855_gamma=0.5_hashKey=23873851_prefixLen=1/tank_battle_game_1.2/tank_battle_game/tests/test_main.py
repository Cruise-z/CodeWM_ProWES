"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """
    Test that the Game class can be initialized correctly.
    
    This test verifies that all required components are properly instantiated
    when creating a new Game object.
    """
    # Create a new game instance
    game = Game()
    
    # Verify that all components are properly initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method_exists():
    """
    Test that the Game class has a run method.
    
    This test ensures that the main game loop method exists and is callable.
    """
    game = Game()
    
    # Verify that the run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement():
    """
    Test that the Tank class can move.
    
    This is a basic test for the tank's movement functionality.
    """
    tank = Tank()
    
    # Verify that the tank has a move method
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))


def test_projectile_movement():
    """
    Test that the Projectile class can move.
    
    This is a basic test for the projectile's movement functionality.
    """
    projectile = Projectile()
    
    # Verify that the projectile has a move method
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))


def test_collision_detection():
    """
    Test that the Collision class can detect collisions.
    
    This is a basic test for the collision detection functionality.
    """
    collision = Collision()
    
    # Verify that the collision detector has a detect method
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))


def test_state_management():
    """
    Test that the State class can manage game state.
    
    This is a basic test for the game state management functionality.
    """
    state = State()
    
    # Verify that the state manager has the required methods
    assert hasattr(state, 'update')
    assert hasattr(state, 'get_state')
    assert hasattr(state, 'set_state')
    assert callable(getattr(state, 'update'))
    assert callable(getattr(state, 'get_state'))
    assert callable(getattr(state, 'set_state'))


def test_core_rule_collision_detection_returns_boolean():
    """
    Test that the collision detection returns a boolean value.
    
    This tests one small core rule: collision detection should return a boolean.
    """
    collision = Collision()
    
    # Call the detect method and verify it returns a boolean
    result = collision.detect()
    assert isinstance(result, bool)