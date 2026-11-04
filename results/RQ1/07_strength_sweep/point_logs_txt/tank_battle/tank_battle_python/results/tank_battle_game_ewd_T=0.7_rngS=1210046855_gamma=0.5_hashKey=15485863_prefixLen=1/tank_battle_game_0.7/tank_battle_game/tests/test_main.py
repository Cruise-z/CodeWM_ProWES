"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    # Verify all components are properly initialized
    assert isinstance(game._tank, Tank)
    assert game._projectile is None
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank can move."""
    tank = Tank(x=10.0, y=10.0, direction=0.0)
    
    # Store initial position
    initial_x = tank._x
    initial_y = tank._y
    
    # Move the tank
    tank.move()
    
    # Position should have changed
    assert tank._x != initial_x or tank._y != initial_y


def test_tank_firing():
    """Test that the Tank can fire a projectile."""
    tank = Tank(x=5.0, y=5.0, direction=45.0)
    
    # Fire projectile
    projectile = tank.fire()
    
    # Should return a projectile
    assert isinstance(projectile, Projectile)
    assert projectile._x == 5.0
    assert projectile._y == 5.0
    assert projectile._direction == 45.0


def test_projectile_movement():
    """Test that the Projectile can move."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = projectile._x
    initial_y = projectile._y
    
    # Move the projectile
    projectile.move()
    
    # Position should have changed
    assert projectile._x != initial_x or projectile._y != initial_y


def test_collision_detection():
    """Test that the Collision system can detect collisions."""
    collision = Collision()
    projectile = Projectile(x=100.0, y=100.0, direction=0.0)  # Off screen
    
    # Should detect collision since projectile is off screen
    assert collision.detect(projectile) is True


def test_game_state_update():
    """Test that the State can be updated."""
    state = State()
    
    # Store initial state
    initial_score = state.get_score()
    initial_round = state.get_round()
    
    # Update state
    state.update()
    
    # Score should have increased
    assert state.get_score() == initial_score + 10
    # Round should have advanced (since score is now 10)
    assert state.get_round() == initial_round + 1


def test_game_run_integration():
    """Integration test for the main game run method."""
    game = Game()
    
    # Run one cycle of the game
    # Note: This test doesn't actually execute the full game loop
    # but verifies that the components can work together
    game._tank.move()
    
    # Fire if possible
    if game._tank.can_fire():
        game._projectile = game._tank.fire()
    
    # Move projectile if exists
    if game._projectile:
        game._projectile.move()
        game._projectile.interact()
        
        # Check for collisions
        if game._collision.detect(game._projectile):
            game._state.update()
            game._projectile = None
        else:
            # Update state when no collision
            game._state.update()
    else:
        # Update state when no projectile is active
        game._state.update()
    
    # Verify state was updated
    assert game._state.get_score() >= 0
    assert game._state.get_round() >= 1