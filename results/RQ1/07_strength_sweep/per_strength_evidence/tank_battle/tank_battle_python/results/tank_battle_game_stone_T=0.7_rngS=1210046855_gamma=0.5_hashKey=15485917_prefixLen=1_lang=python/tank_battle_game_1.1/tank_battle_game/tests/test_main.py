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
    Test that the Game class can be initialized correctly.
    
    This test verifies that the Game object is properly instantiated
    with all required components.
    """
    # Create a Game instance
    game = Game()
    
    # Verify that all required components are present
    assert hasattr(game, '_tank')
    assert isinstance(game._tank, Tank)
    
    assert hasattr(game, '_projectile')
    assert isinstance(game._projectile, Projectile)
    
    assert hasattr(game, '_collision')
    assert isinstance(game._collision, Collision)
    
    assert hasattr(game, '_state')
    assert isinstance(game._state, State)


def test_game_run_method():
    """
    Test that the Game.run() method executes without errors.
    
    This test verifies that the main game loop can be executed
    and returns the expected string message.
    """
    # Create a Game instance
    game = Game()
    
    # Call the run method and check return value
    result = game.run()
    
    # Verify that the method returns the expected string
    assert result == "Game is running"


def test_tank_movement():
    """
    Test that the Tank class can move without errors.
    
    This test verifies that the tank's move method can be called
    without throwing exceptions.
    """
    # Create a Tank instance
    tank = Tank()
    
    # Call the move method - should not raise an exception
    tank.move()


def test_tank_firing():
    """
    Test that the Tank class can fire without errors.
    
    This test verifies that the tank's fire method can be called
    without throwing exceptions.
    """
    # Create a Tank instance
    tank = Tank()
    
    # Call the fire method - should not raise an exception
    tank.fire()


def test_projectile_movement():
    """
    Test that the Projectile class can move without errors.
    
    This test verifies that the projectile's move method can be called
    without throwing exceptions.
    """
    # Create a Projectile instance
    projectile = Projectile()
    
    # Call the move method - should not raise an exception
    projectile.move()


def test_projectile_interaction():
    """
    Test that the Projectile class can interact without errors.
    
    This test verifies that the projectile's interact method can be called
    without throwing exceptions.
    """
    # Create a Projectile instance
    projectile = Projectile()
    
    # Call the interact method - should not raise an exception
    projectile.interact()


def test_collision_detection():
    """
    Test that the Collision class can detect collisions without errors.
    
    This test verifies that the collision detection method can be called
    without throwing exceptions.
    """
    # Create a Collision instance
    collision = Collision()
    
    # Call the detect method - should not raise an exception
    collision.detect()


def test_state_update():
    """
    Test that the State class can update without errors.
    
    This test verifies that the state update method can be called
    without throwing exceptions.
    """
    # Create a State instance
    state = State()
    
    # Call the update method - should not raise an exception
    state.update()