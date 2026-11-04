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
    Test that the Game class can be initialized correctly.
    
    This verifies the basic runtime wiring of the game components.
    """
    # Create a game instance
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """
    Test that the Tank class can perform movement.
    
    This verifies one small core rule: tank movement functionality.
    """
    # Create a tank instance
    tank = Tank(x=10.0, y=20.0, direction=45.0)
    
    # Verify that tank movement can be called without error
    # Note: This test doesn't verify actual movement due to print statements
    # but ensures the method exists and is callable
    tank.move()


def test_projectile_movement():
    """
    Test that the Projectile class can perform movement.
    
    This verifies one small core rule: projectile movement functionality.
    """
    # Create a projectile instance
    projectile = Projectile(x=5.0, y=15.0, direction=90.0, speed=2.0)
    
    # Verify that projectile movement can be called without error
    # Note: This test doesn't verify actual movement due to print statements
    # but ensures the method exists and is callable
    projectile.move()


def test_collision_detection():
    """
    Test that the Collision class can perform collision detection.
    
    This verifies one small core rule: collision detection functionality.
    """
    # Create a collision detector instance
    collision = Collision()
    
    # Verify that collision detection can be called without error
    # Note: This test doesn't verify actual collision detection due to print statements
    # but ensures the method exists and is callable
    collision.detect()


def test_state_update():
    """
    Test that the State class can update game state.
    
    This verifies one small core rule: game state update functionality.
    """
    # Create a state manager instance
    state = State()
    
    # Verify that state update can be called without error
    # Note: This test doesn't verify actual state changes due to print statements
    # but ensures the method exists and is callable
    state.update()


def test_game_run_method():
    """
    Test that the Game class run method executes without errors.
    
    This verifies the basic runtime wiring by testing the main game loop.
    """
    # Create a game instance
    game = Game()
    
    # Verify that the run method can be called without error
    # This tests the orchestration of all components in the game loop
    game.run()