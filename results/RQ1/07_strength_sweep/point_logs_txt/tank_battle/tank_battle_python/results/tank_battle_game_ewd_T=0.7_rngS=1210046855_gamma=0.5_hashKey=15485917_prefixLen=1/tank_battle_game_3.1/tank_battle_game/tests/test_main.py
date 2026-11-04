"""
Protocol test for the tank battle game.

This test file ensures that the basic runtime wiring and core rule
functionality work as expected according to the protocol.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank can move."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank._x_position
    initial_y = tank._y_position
    
    # Move the tank
    tank.move()
    
    # Check that position has changed
    assert tank._x_position > initial_x
    assert tank._y_position > initial_y


def test_tank_firing():
    """Test that the Tank can fire a projectile."""
    tank = Tank()
    
    # Fire the tank
    result = tank.fire()
    
    # Check that firing was successful
    assert result is True
    assert tank._is_firing is True


def test_projectile_movement():
    """Test that the Projectile can move."""
    projectile = Projectile()
    
    # Store initial position
    initial_x = projectile._x_position
    initial_y = projectile._y_position
    
    # Move the projectile
    projectile.move()
    
    # Check that position has changed
    assert projectile._x_position > initial_x
    assert projectile._y_position > initial_y


def test_projectile_interaction():
    """Test that the Projectile can interact with environment."""
    projectile = Projectile()
    
    # Interact with environment
    result = projectile.interact()
    
    # Check that interaction was successful
    assert result is True


def test_collision_detection():
    """Test that Collision can detect collisions."""
    collision = Collision()
    
    # Perform collision detection
    result = collision.detect()
    
    # Check that detection was performed (returns False in this simple case)
    assert result is False


def test_state_update():
    """Test that State can update based on events."""
    state = State()
    
    # Store initial state
    initial_score = state._score
    initial_game_over = state._game_over
    initial_round = state._round_number
    
    # Update state with no collision
    state.update(False)
    
    # Check that state has updated correctly
    assert state._score == initial_score  # No change since no collision
    assert state._game_over == initial_game_over  # No change
    assert state._round_number == initial_round + 1  # Round incremented


def test_full_game_run():
    """Test a complete game run cycle."""
    game = Game()
    
    # Run one cycle of the game
    game.run()
    
    # Verify that all components were called (through printed output)
    # Note: This is a basic smoke test - in a more comprehensive test
    # we would capture the printed output or use mocks
    assert isinstance(game, Game)