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
    Test that the Game class can be initialized without errors.
    
    This verifies the basic runtime wiring of the game components.
    """
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule_collision_detection():
    """
    Test the collision detection rule with a simple case.
    
    This tests one small core rule: collision detection returns a boolean.
    """
    collision = Collision()
    
    # The collision detection should return a boolean value
    result = collision.detect()
    assert isinstance(result, bool)


def test_game_run_method_exists():
    """
    Test that the Game class has a run method that can be called.
    
    This ensures the basic orchestration interface works.
    """
    game = Game()
    
    # The run method should exist and be callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement_and_firing():
    """
    Test that Tank class has movement and firing methods.
    
    This verifies the domain entity interface.
    """
    tank = Tank()
    
    # Tank should have move and fire methods
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'move'))
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement_and_interaction():
    """
    Test that Projectile class has movement and interaction methods.
    
    This verifies the domain entity interface.
    """
    projectile = Projectile()
    
    # Projectile should have move and interact methods
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'move'))
    assert callable(getattr(projectile, 'interact'))


def test_state_update():
    """
    Test that State class has an update method.
    
    This verifies the pure rule interface.
    """
    state = State()
    
    # State should have update method
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))