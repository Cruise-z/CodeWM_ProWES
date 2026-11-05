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
    Test that the Tank class can move.
    
    This verifies one small core rule: tank movement functionality.
    """
    # Create a tank instance
    tank = Tank(position=(10.0, 10.0), direction=45.0)
    
    # Verify initial state
    assert tank.position == (10.0, 10.0)
    assert tank.direction == 45.0
    
    # Test movement (this should not raise an exception)
    tank.move()
    
    # The exact behavior of move() is implementation-dependent,
    # but it should not fail when called


def test_projectile_movement():
    """
    Test that the Projectile class can move.
    
    This verifies one small core rule: projectile movement functionality.
    """
    # Create a projectile instance
    projectile = Projectile(position=(0.0, 0.0), velocity=(1.0, 1.0))
    
    # Verify initial state
    assert projectile.position == (0.0, 0.0)
    assert projectile.velocity == (1.0, 1.0)
    
    # Test movement (this should not raise an exception)
    projectile.move()
    
    # The exact behavior of move() is implementation-dependent,
    # but it should not fail when called


def test_collision_detection():
    """
    Test that the Collision class can perform detection.
    
    This verifies one small core rule: collision detection functionality.
    """
    # Create a collision detector instance
    collision = Collision()
    
    # Test collision detection (this should not raise an exception)
    result = collision.detect()
    
    # The exact behavior of detect() is implementation-dependent,
    # but it should not fail when called and should return a boolean
    assert isinstance(result, bool)


def test_state_update():
    """
    Test that the State class can update game state.
    
    This verifies one small core rule: game state management functionality.
    """
    # Create a state manager instance
    state = State()
    
    # Verify initial state
    assert state._game_state["score"] == 0
    assert state._game_state["health"] == 100
    assert state._game_state["level"] == 1
    assert state._game_state["game_over"] is False
    
    # Test state update (this should not raise an exception)
    state.update()
    
    # The exact behavior of update() is implementation-dependent,
    # but it should not fail when called


def test_game_run_method_exists():
    """
    Test that the Game class has a run method.
    
    This verifies the basic runtime wiring of the main game loop.
    """
    # Create a game instance
    game = Game()
    
    # Verify that the run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))