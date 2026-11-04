"""
Protocol test for the tank battle game.

This test ensures that the basic runtime wiring works correctly
and validates one small core rule from the game logic.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game()
    
    # Check that all required components are initialized
    assert game._tank is not None
    assert game._collision is not None
    assert game._state is not None
    assert game._projectile is None


def test_tank_movement():
    """Test that the Tank can move."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank._x
    initial_y = tank._y
    
    # Move the tank
    tank.move()
    
    # Check that position has changed
    assert tank._x == initial_x + 1.0
    assert tank._y == initial_y + 1.0


def test_tank_firing():
    """Test that the Tank can fire a projectile."""
    tank = Tank()
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Check that a projectile was created
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Check that the firing flag is reset
    assert not tank.can_fire()


def test_projectile_movement():
    """Test that the Projectile can move."""
    projectile = Projectile(0.0, 0.0)
    
    # Store initial position
    initial_y = projectile._y
    
    # Move the projectile
    projectile.move()
    
    # Check that position has changed
    assert projectile._y == initial_y + 5.0


def test_collision_detection():
    """Test that the Collision system can detect collisions."""
    collision = Collision()
    tank = Tank()
    
    # Create a projectile at the same position as the tank
    projectile = Projectile(tank._x, tank._y)
    
    # Check for collision
    result = collision.detect(projectile, tank)
    
    # Should detect a collision due to the simple distance-based logic
    assert result is True


def test_game_state_initialization():
    """Test that the State can be initialized."""
    state = State()
    
    # Initialize the state
    state.initialize()
    
    # Check initial values
    assert state._game_over is False
    assert state._score == 0


def test_game_state_update():
    """Test that the State can update correctly."""
    state = State()
    state.initialize()
    
    # Update the state
    state.update()
    
    # Check that score increased
    assert state._score == 1
    
    # Check that game is not over yet
    assert state._game_over is False


def test_full_game_flow():
    """Test a basic game flow from initialization to completion."""
    game = Game()
    
    # Initialize game state
    game._state.initialize()
    
    # Simulate a few game steps
    game._tank.move()
    
    # Fire projectile
    projectile = game._tank.fire()
    game._projectile = projectile
    
    # Move projectile
    if game._projectile:
        game._projectile.move()
        
        # Check for collision
        if game._collision.detect(game._projectile, game._tank):
            game._projectile.interact()
            game._state.update()
            game._projectile = None
    
    # Game should not be over yet
    assert game._state.is_game_over() is False