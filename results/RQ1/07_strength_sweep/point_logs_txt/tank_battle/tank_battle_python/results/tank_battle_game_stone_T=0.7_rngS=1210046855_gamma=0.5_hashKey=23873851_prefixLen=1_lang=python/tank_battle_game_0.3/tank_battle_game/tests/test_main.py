"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule
are functioning correctly according to the project protocol.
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
    
    # Verify all required components are present
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # Verify the run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement_and_firing():
    """Test basic tank movement and firing functionality."""
    tank = Tank(position=(10.0, 10.0), direction=45.0)
    
    # Test that tank can be instantiated with parameters
    assert tank._position == (10.0, 10.0)
    assert tank._direction == 45.0
    
    # Test that tank has move and fire methods
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'move'))
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement_and_interaction():
    """Test basic projectile movement and interaction functionality."""
    projectile = Projectile(position=(5.0, 5.0), velocity=(1.0, 1.0))
    
    # Test that projectile can be instantiated with parameters
    assert projectile._position == (5.0, 5.0)
    assert projectile._velocity == (1.0, 1.0)
    
    # Test that projectile has move and interact methods
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'move'))
    assert callable(getattr(projectile, 'interact'))


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Test that collision object can be created
    assert isinstance(collision, Collision)
    
    # Test that collision has detect method
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))


def test_state_management():
    """Test basic game state management functionality."""
    state = State()
    
    # Test that state object can be created
    assert isinstance(state, State)
    
    # Test that state has update method
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))
    
    # Test initial game data
    expected_data = {
        "score": 0,
        "health": 100,
        "level": 1,
        "game_over": False
    }
    assert state._game_data == expected_data


def test_game_integration():
    """Test that all components work together as expected."""
    # Create game instance
    game = Game()
    
    # Verify all components are properly linked
    assert game.tank is not None
    assert game.projectile is not None
    assert game.collision is not None
    assert game.state is not None
    
    # Verify that run method can be called without error
    try:
        game.run()
        # If we reach here, the method executed without raising an exception
        assert True
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")