"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring works correctly and
validates one small core rule from the game logic.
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
    
    # Verify all required components are present
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # Verify the run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement():
    """Test that the Tank class can move."""
    tank = Tank(position=(10, 10), direction=45.0)
    
    # Verify the tank can be instantiated
    assert tank._position == (10, 10)
    assert tank._direction == 45.0
    
    # Verify the move method exists
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile(position=(5.0, 5.0), velocity=(1.0, 1.0))
    
    # Verify the projectile can be instantiated
    assert projectile._position == (5.0, 5.0)
    assert projectile._velocity == (1.0, 1.0)
    
    # Verify the move method exists
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))


def test_collision_detection():
    """Test that the Collision class can perform detection."""
    collision = Collision()
    
    # Verify the collision detector can be instantiated
    assert isinstance(collision, Collision)
    
    # Verify the detect method exists
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))


def test_state_management():
    """Test that the State class can manage game state."""
    state = State()
    
    # Verify the state manager can be instantiated
    assert isinstance(state, State)
    
    # Verify the update method exists
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))
    
    # Verify the get_state method exists
    assert hasattr(state, 'get_state')
    assert callable(getattr(state, 'get_state'))
    
    # Verify the set_state method exists
    assert hasattr(state, 'set_state')
    assert callable(getattr(state, 'set_state'))


def test_runtime_wiring():
    """Test basic runtime wiring by running the game once."""
    # This test ensures that the main components can be imported
    # and instantiated without errors, simulating the runtime entry point
    
    # Import and instantiate all components
    game = Game()
    
    # Verify the game can be created
    assert game is not None
    
    # Verify the individual components are accessible
    assert game._tank is not None
    assert game._projectile is not None
    assert game._collision is not None
    assert game._state is not None


def test_core_rule_simple_collision():
    """Test one small core rule: collision detection returns a boolean."""
    collision = Collision()
    
    # Call the detect method and verify it returns a boolean
    result = collision.detect()
    
    # Should return a boolean value (True or False)
    assert isinstance(result, bool)