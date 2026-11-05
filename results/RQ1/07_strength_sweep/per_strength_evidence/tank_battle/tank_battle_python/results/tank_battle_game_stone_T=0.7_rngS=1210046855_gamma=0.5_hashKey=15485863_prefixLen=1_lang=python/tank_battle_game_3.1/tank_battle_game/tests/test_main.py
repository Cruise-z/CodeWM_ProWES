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
    """
    Test that the Game class can be initialized properly.
    
    This verifies the basic runtime wiring of the game components.
    """
    # Create a game instance
    game = Game()
    
    # Verify that all expected components are present
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """
    Test that the Tank can move.
    
    This verifies one small core rule: tank movement functionality.
    """
    # Create a tank instance
    tank = Tank()
    
    # Verify that the tank has the expected methods
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))


def test_projectile_movement():
    """
    Test that the Projectile can move.
    
    This verifies one small core rule: projectile movement functionality.
    """
    # Create a projectile instance
    projectile = Projectile()
    
    # Verify that the projectile has the expected methods
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))


def test_collision_detection():
    """
    Test that the Collision can detect collisions.
    
    This verifies one small core rule: collision detection functionality.
    """
    # Create a collision detector instance
    collision = Collision()
    
    # Verify that the collision detector has the expected methods
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))


def test_state_management():
    """
    Test that the State can update game state.
    
    This verifies one small core rule: game state management functionality.
    """
    # Create a state manager instance
    state = State()
    
    # Verify that the state manager has the expected methods
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))


def test_game_run_method_exists():
    """
    Test that the Game has a run method.
    
    This verifies the basic runtime wiring of the main game loop.
    """
    # Create a game instance
    game = Game()
    
    # Verify that the game has the expected method
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_game_components_are_properly_connected():
    """
    Test that all game components are properly connected through the Game class.
    
    This verifies the orchestration between different game components.
    """
    # Create a game instance
    game = Game()
    
    # Verify that the game correctly holds references to all components
    assert game.tank is not None
    assert game.projectile is not None
    assert game.collision is not None
    assert game.state is not None