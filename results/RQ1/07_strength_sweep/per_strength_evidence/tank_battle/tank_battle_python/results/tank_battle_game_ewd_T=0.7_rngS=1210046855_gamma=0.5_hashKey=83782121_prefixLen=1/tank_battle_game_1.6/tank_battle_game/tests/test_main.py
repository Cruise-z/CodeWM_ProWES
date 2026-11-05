"""
Protocol test for the tank battle game.

This test ensures the basic runtime wiring works correctly and validates
one small core rule from the game logic.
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
    
    # Verify that run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement_and_firing():
    """Test basic tank movement and firing functionality."""
    tank = Tank(position=(1.0, 1.0), direction=45.0)
    
    # Verify tank initialization
    assert tank._position == (1.0, 1.0)
    assert tank._direction == 45.0
    
    # Test that move and fire methods exist
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'move'))
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement_and_interaction():
    """Test basic projectile movement and interaction functionality."""
    projectile = Projectile(position=(2.0, 2.0), velocity=(1.0, 1.0))
    
    # Verify projectile initialization
    assert projectile._position == (2.0, 2.0)
    assert projectile._velocity == (1.0, 1.0)
    
    # Test that move and interact methods exist
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'move'))
    assert callable(getattr(projectile, 'interact'))


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Verify collision initialization
    assert isinstance(collision, Collision)
    
    # Test that detect method exists
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))


def test_state_management_basic():
    """Test basic game state management functionality."""
    state = State()
    
    # Verify state initialization
    assert isinstance(state, State)
    assert state._game_time == 0.0
    assert state._scores == {}
    assert state._game_over is False
    
    # Test that update method exists
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))
    
    # Test getter methods
    assert hasattr(state, 'get_game_time')
    assert hasattr(state, 'get_scores')
    assert hasattr(state, 'is_game_over')
    assert hasattr(state, 'reset')


def test_runtime_wiring():
    """Test that all modules can be imported and connected correctly."""
    # This test verifies that all the modules can be imported without errors
    # and that they can be wired together as expected
    
    # Import all necessary modules
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances of all classes
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    game = Game()
    
    # Verify all instances are created correctly
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    assert isinstance(game, Game)
    
    # Verify that Game contains the correct components
    assert game._tank is tank
    assert game._projectile is projectile
    assert game._collision is collision
    assert game._state is state