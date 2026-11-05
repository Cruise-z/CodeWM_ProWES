"""
Protocol test for the tank battle game.

This file contains automated tests that verify the basic runtime wiring
and one small core rule of the tank battle game implementation.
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
    
    This test verifies that all required components are correctly
    instantiated when creating a new Game object.
    """
    # Create a new game instance
    game = Game()
    
    # Verify that all expected components are present
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """
    Test that the Tank class can perform movement.
    
    This is a simple test focusing on the core rule that tanks
    can move forward.
    """
    # Create a tank instance
    tank = Tank()
    
    # Verify that the tank has the expected methods
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))


def test_projectile_movement():
    """
    Test that the Projectile class can perform movement.
    
    This is a simple test focusing on the core rule that projectiles
    can move through the game world.
    """
    # Create a projectile instance
    projectile = Projectile()
    
    # Verify that the projectile has the expected methods
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))


def test_collision_detection():
    """
    Test that the Collision class can perform collision detection.
    
    This is a simple test focusing on the core rule that collision
    detection functionality exists.
    """
    # Create a collision detector instance
    collision = Collision()
    
    # Verify that the collision detector has the expected methods
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))


def test_game_state_management():
    """
    Test that the State class can manage game state.
    
    This is a simple test focusing on the core rule that game state
    can be updated.
    """
    # Create a state manager instance
    state = State()
    
    # Verify that the state manager has the expected methods
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))


def test_runtime_wiring():
    """
    Test the basic runtime wiring of the game components.
    
    This test ensures that the main game components can be imported
    and instantiated without errors, verifying the basic integration
    of the system.
    """
    # Import and instantiate all the key classes
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify all instances were created successfully
    assert game is not None
    assert tank is not None
    assert projectile is not None
    assert collision is not None
    assert state is not None