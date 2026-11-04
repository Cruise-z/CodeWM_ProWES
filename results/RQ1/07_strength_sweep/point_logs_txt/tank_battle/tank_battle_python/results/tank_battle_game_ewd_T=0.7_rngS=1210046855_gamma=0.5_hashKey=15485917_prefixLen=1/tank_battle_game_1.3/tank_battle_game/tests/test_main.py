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
    Test that the Game class can be initialized successfully.
    
    This verifies the basic runtime wiring of the game components.
    """
    game = Game()
    
    # Verify all required components are properly instantiated
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """
    Test basic tank movement functionality.
    
    This tests one small core rule: tank movement logic.
    """
    tank = Tank()
    
    # Store initial position
    initial_x = tank._x
    
    # Move the tank
    tank.move()
    
    # Verify position changed as expected
    assert tank._x == initial_x + 1.0


def test_projectile_movement():
    """
    Test basic projectile movement functionality.
    
    This tests one small core rule: projectile movement logic.
    """
    projectile = Projectile()
    
    # Set initial position and direction
    projectile.set_position(0.0, 0.0)
    projectile.set_direction(1.0)
    
    # Store initial position
    initial_x = projectile._x
    
    # Move the projectile
    projectile.move()
    
    # Verify position changed as expected
    assert projectile._x == initial_x + 2.0 * projectile._direction


def test_collision_detection():
    """
    Test basic collision detection functionality.
    
    This tests one small core rule: collision detection logic.
    """
    tank = Tank()
    projectile = Projectile()
    
    # Set projectile to be active and at a known position
    projectile.set_position(0.0, 0.0)
    projectile._active = True
    
    # Test collision detection when projectile is at tank position
    collision = Collision()
    result = collision.detect(tank, projectile)
    
    # Should detect collision since both are at origin
    assert result is True


def test_game_state_update():
    """
    Test basic game state update functionality.
    
    This tests one small core rule: game state update logic.
    """
    state = State()
    
    # Initial score should be 0
    assert state.get_score() == 0
    
    # Update state with collision result
    state.update(True)
    
    # Score should have increased
    assert state.get_score() == 1


def test_runtime_wiring():
    """
    Test basic runtime wiring of the game components.
    
    This ensures that all modules can be imported and used together correctly.
    """
    # Import and create all components
    game = Game()
    
    # Verify that all components can be accessed
    assert hasattr(game, 'tank')
    assert hasattr(game, 'projectile')
    assert hasattr(game, 'collision')
    assert hasattr(game, 'state')
    
    # Verify that the components are of correct types
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)