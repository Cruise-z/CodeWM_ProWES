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
    when creating a new Game instance.
    """
    # Create a new game instance
    game = Game()
    
    # Verify that all components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_collision_detection():
    """
    Test the collision detection logic with a simple case.
    
    This test verifies that the collision detection works correctly
    for a basic scenario where a tank and projectile are close enough to collide.
    """
    # Create test objects
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.0))
    
    # Create collision detector
    collision = Collision()
    
    # Check for collision - should return True since distance is 0.5 < sqrt(1.0)
    result = collision.detect(tank, projectile)
    
    # Verify collision was detected
    assert result is True


def test_collision_detection_no_collision():
    """
    Test the collision detection logic when no collision occurs.
    
    This test verifies that the collision detection correctly returns False
    when a tank and projectile are far enough apart.
    """
    # Create test objects
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(2.0, 0.0))
    
    # Create collision detector
    collision = Collision()
    
    # Check for collision - should return False since distance is 2.0 > sqrt(1.0)
    result = collision.detect(tank, projectile)
    
    # Verify no collision was detected
    assert result is False


def test_game_run_method_exists():
    """
    Test that the Game class has a run method.
    
    This test ensures that the main game orchestration method exists
    and can be called without errors.
    """
    # Create a new game instance
    game = Game()
    
    # Verify that run method exists and can be called
    # Note: We're not actually running the game loop here,
    # just verifying the method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement_and_firing_methods_exist():
    """
    Test that Tank class has required methods.
    
    This test verifies that the Tank class has the expected methods
    for movement and firing operations.
    """
    # Create a tank instance
    tank = Tank()
    
    # Verify that required methods exist
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'move'))
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement_and_interaction_methods_exist():
    """
    Test that Projectile class has required methods.
    
    This test verifies that the Projectile class has the expected methods
    for movement and interaction operations.
    """
    # Create a projectile instance
    projectile = Projectile()
    
    # Verify that required methods exist
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'move'))
    assert callable(getattr(projectile, 'interact'))


def test_state_management_methods_exist():
    """
    Test that State class has required methods.
    
    This test verifies that the State class has the expected methods
    for game state management.
    """
    # Create a state instance
    state = State()
    
    # Verify that required methods exist
    assert hasattr(state, 'update')
    assert hasattr(state, 'get_state')
    assert hasattr(state, 'set_state')
    assert callable(getattr(state, 'update'))
    assert callable(getattr(state, 'get_state'))
    assert callable(getattr(state, 'set_state'))


def test_state_initialization():
    """
    Test that State class initializes with correct default values.
    
    This test verifies that the game state starts with the expected
    default values for score, health, level, and game over status.
    """
    # Create a state instance
    state = State()
    
    # Get the current state
    current_state = state.get_state()
    
    # Verify default values
    assert current_state["score"] == 0
    assert current_state["health"] == 100
    assert current_state["level"] == 1
    assert current_state["is_game_over"] is False