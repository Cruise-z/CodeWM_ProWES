"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule
are working correctly according to the project protocol.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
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


def test_tank_movement_and_firing():
    """Test basic tank movement and firing functionality."""
    tank = Tank(position=(10.0, 10.0), direction=45.0)
    
    # Verify tank initialization
    assert tank._position == (10.0, 10.0)
    assert tank._direction == 45.0
    
    # Verify movement and firing methods exist
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'move'))
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement_and_interaction():
    """Test basic projectile movement and interaction functionality."""
    projectile = Projectile(position=(5.0, 5.0), velocity=(1.0, 1.0))
    
    # Verify projectile initialization
    assert projectile._position == (5.0, 5.0)
    assert projectile._velocity == (1.0, 1.0)
    
    # Verify movement and interaction methods exist
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'move'))
    assert callable(getattr(projectile, 'interact'))


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Verify collision detection methods exist
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))


def test_game_state_management():
    """Test basic game state management functionality."""
    state = State()
    
    # Verify initial state
    expected_state = {
        'score': 0,
        'health': 100,
        'round': 1,
        'game_over': False
    }
    assert state.get_state() == expected_state
    
    # Verify state update methods exist
    assert hasattr(state, 'update')
    assert hasattr(state, 'get_state')
    assert hasattr(state, 'set_state')
    assert callable(getattr(state, 'update'))
    assert callable(getattr(state, 'get_state'))
    assert callable(getattr(state, 'set_state'))


def test_runtime_wiring():
    """Test that all components can be imported and wired together."""
    # This test verifies the basic import and instantiation
    # of all required classes as specified in the protocol
    
    # Import and instantiate all components
    game_components = [
        Game,
        Tank,
        Projectile,
        Collision,
        State
    ]
    
    for component in game_components:
        # Each component should be instantiable
        instance = component()
        assert instance is not None