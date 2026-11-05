"""
Protocol test for the tank battle game.

This file contains automated tests that verify the basic runtime wiring
and one small core rule of the tank battle game protocol.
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
    
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """
    Test that the Tank class can perform movement.
    
    This verifies one small core rule: tank movement functionality.
    """
    tank = Tank()
    
    # Store initial position
    initial_x = tank._x_position
    initial_y = tank._y_position
    
    # Perform movement
    tank.move()
    
    # Check that position has changed
    assert tank._x_position > initial_x
    assert tank._y_position > initial_y


def test_tank_firing():
    """
    Test that the Tank class can fire a projectile.
    
    This verifies one small core rule: tank firing functionality.
    """
    tank = Tank()
    
    # Ensure tank is not firing initially
    assert tank._is_firing is False
    
    # Fire projectile
    result = tank.fire()
    
    # Check that firing was successful and state updated
    assert result is True
    assert tank._is_firing is True


def test_projectile_movement():
    """
    Test that the Projectile class can move.
    
    This verifies one small core rule: projectile movement functionality.
    """
    projectile = Projectile()
    
    # Store initial position
    initial_x = projectile._x_position
    initial_y = projectile._y_position
    
    # Perform movement
    projectile.move()
    
    # Check that position has changed
    assert projectile._x_position > initial_x
    assert projectile._y_position > initial_y


def test_projectile_interaction():
    """
    Test that the Projectile class can interact with environment.
    
    This verifies one small core rule: projectile interaction functionality.
    """
    projectile = Projectile()
    
    # Ensure projectile is not active initially
    assert projectile._is_active is False
    
    # Perform interaction
    result = projectile.interact()
    
    # Check that interaction was successful and state updated
    assert result is True
    assert projectile._is_active is True


def test_collision_detection():
    """
    Test that the Collision class can detect collisions.
    
    This verifies one small core rule: collision detection functionality.
    """
    collision = Collision()
    
    # Perform collision detection
    result = collision.detect()
    
    # Check that detection returned expected type
    assert result is False


def test_state_update():
    """
    Test that the State class can update game state.
    
    This verifies one small core rule: game state update functionality.
    """
    state = State()
    
    # Store initial state
    initial_score = state._score
    initial_health = state._health
    initial_game_over = state._game_over
    initial_round_complete = state._round_complete
    
    # Update state with no collision
    state.update(False)
    
    # Check that state was updated correctly
    assert state._score == initial_score
    assert state._health == initial_health
    assert state._game_over == initial_game_over
    assert state._round_complete == initial_round_complete
    
    # Update state with collision
    state.update(True)
    
    # Check that state was updated correctly after collision
    assert state._score == initial_score + 100
    assert state._health == initial_health - 10
    assert state._game_over == initial_game_over
    assert state._round_complete == initial_round_complete