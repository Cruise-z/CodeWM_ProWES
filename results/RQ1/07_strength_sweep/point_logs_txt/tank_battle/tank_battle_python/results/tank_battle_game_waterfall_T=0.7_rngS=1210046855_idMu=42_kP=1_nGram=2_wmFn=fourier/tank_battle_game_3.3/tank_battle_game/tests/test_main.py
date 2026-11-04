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
    
    This test verifies that all required components are correctly instantiated
    when creating a new Game object.
    """
    # Create a new game instance
    game = Game()
    
    # Verify that all components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None


def test_tank_movement():
    """
    Test that the Tank class can move properly.
    
    This test checks that the tank's position changes when the move method is called.
    """
    # Create a new tank instance
    tank = Tank()
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move()
    
    # Verify that the position has changed
    assert tank.x == initial_x + 1.0
    assert tank.y == initial_y


def test_projectile_creation():
    """
    Test that Projectiles are created correctly.
    
    This test ensures that Projectiles are initialized with correct starting positions.
    """
    # Create a new projectile at position (10, 20)
    projectile = Projectile(10.0, 20.0)
    
    # Verify initial position
    assert projectile.x == 10.0
    assert projectile.y == 20.0
    assert projectile.speed == 5.0


def test_collision_detection():
    """
    Test that collision detection works correctly.
    
    This test verifies that collision detection returns the expected result
    when a tank and projectile are at specified positions.
    """
    # Create a tank at position (0, 0)
    tank = Tank()
    tank.x = 0.0
    tank.y = 0.0
    
    # Create a projectile at position (15, 0)
    projectile = Projectile(15.0, 0.0)
    
    # Create collision detector
    collision = Collision()
    
    # Check if collision occurs (should be False since distance is 15 > 20)
    result = collision.detect(tank, projectile)
    assert result is False
    
    # Move projectile closer to tank
    projectile.x = 19.0
    projectile.y = 0.0
    
    # Check if collision occurs now (should be True since distance is 19 < 20)
    result = collision.detect(tank, projectile)
    assert result is True


def test_game_state_management():
    """
    Test that game state management works correctly.
    
    This test ensures that score tracking and game over conditions work properly.
    """
    # Create a new state instance
    state = State()
    
    # Initialize the state
    state.initialize()
    
    # Verify initial state
    assert state.score == 0
    assert state.game_over is False
    
    # Update score multiple times
    state.update_score()
    state.update_score()
    
    # Verify updated score
    assert state.score == 2
    
    # Set game over condition
    state.set_game_over(True)
    assert state.game_over is True
    
    # Check if game is over
    assert state.is_game_over() is True


def test_runtime_wiring():
    """
    Test that the main runtime components can be wired together properly.
    
    This test ensures that the main modules can be imported and used without issues,
    verifying the basic runtime setup.
    """
    # Import all the required classes
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Verify all classes can be instantiated
    game = Game()
    tank = Tank()
    projectile = Projectile(0.0, 0.0)
    collision = Collision()
    state = State()
    
    # Verify all instances are created correctly
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)