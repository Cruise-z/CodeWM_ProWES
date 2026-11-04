"""
Protocol test for the tank battle game.

This module contains automated tests that verify the basic runtime wiring
and one small core rule of the tank battle game.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """
    Test that the Game class can be initialized properly.
    
    This test verifies that the Game object is created with all required
    components and that they are of the correct types.
    """
    # Create a Game instance
    game = Game()
    
    # Verify that the game has the expected components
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


def test_tank_movement_and_firing():
    """
    Test basic tank movement and firing functionality.
    
    This test verifies that the Tank class can perform movement and firing actions.
    """
    # Create a Tank instance
    tank = Tank(position=(10.0, 20.0))
    
    # Verify that the tank has the expected initial position
    assert tank._position == (10.0, 20.0)
    
    # Test that move method exists
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))
    
    # Test that fire method exists
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement():
    """
    Test projectile movement functionality.
    
    This test verifies that the Projectile class can update its position correctly.
    """
    # Create a Projectile instance with initial position and velocity
    projectile = Projectile(
        position=(5.0, 15.0),
        velocity=(2.0, 3.0)
    )
    
    # Verify initial state
    assert projectile._position == (5.0, 15.0)
    assert projectile._velocity == (2.0, 3.0)
    
    # Test that move method exists and works
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))
    
    # Call move to update position
    projectile.move()
    
    # Verify updated position
    assert projectile._position == (7.0, 18.0)


def test_collision_detection():
    """
    Test collision detection functionality.
    
    This test verifies that the Collision class can perform collision detection.
    """
    # Create a Collision instance
    collision = Collision()
    
    # Test that detect method exists
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))
    
    # Test that detect returns a boolean value
    result = collision.detect()
    assert isinstance(result, bool)


def test_game_state_management():
    """
    Test game state management functionality.
    
    This test verifies that the State class can manage game state correctly.
    """
    # Create a State instance
    state = State()
    
    # Verify initial state
    expected_initial_state = {
        "score": 0,
        "health": 100,
        "level": 1,
        "is_game_over": False
    }
    assert state.get_state() == expected_initial_state
    
    # Test that update method exists
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))
    
    # Test that set_state method exists
    assert hasattr(state, 'set_state')
    assert callable(getattr(state, 'set_state'))
    
    # Test setting new state
    new_state = {"score": 100, "health": 80}
    state.set_state(new_state)
    
    # Verify the state was updated
    assert state.get_state()["score"] == 100
    assert state.get_state()["health"] == 80